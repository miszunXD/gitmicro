package com.miszunXD.gitmicro.client;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder;
import com.miszunXD.gitmicro.exception.GithubUnavailableException;
import com.miszunXD.gitmicro.exception.RepositoryNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;

import java.time.Instant;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.stubbing.Scenario.STARTED;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@EnableWireMock(@ConfigureWireMock(
        name = "github",
        filesUnderClasspath = "wiremock/github",
        baseUrlProperties = "spring.cloud.openfeign.client.config.githubClient.url"))
public class GithubClientTest {

    private static final String BODY_FILE = "repos/repo.json";
    private static final String OWNER = "owner";
    private static final String REPO = "repo";
    private static final String PATH = "/repos/" + OWNER + "/" + REPO;
    private static final int MAX_ATTEMPTS = 3;
    private static final String RETRY_SCENARIO = "retry";
    private static final String EXPECTED_FULL_NAME = "owner/repo";

    @InjectWireMock("github")
    WireMockServer wiremock;

    @Autowired
    GithubClient githubClient;

    @BeforeEach
    void reset() {
        wiremock.resetAll();
    }

    @Test
    void shouldReturnRepositoryWhenGithubRespondsOk() {
        stubSuccess();

        GithubRepoResponse result = githubClient.getRepository(OWNER, REPO);

        assertThat(result.fullName()).isEqualTo(EXPECTED_FULL_NAME);
        assertThat(result.description()).isEqualTo("test test test");
        assertThat(result.cloneUrl()).isEqualTo("https://github.com/owner/repo.git");
        assertThat(result.stars()).isEqualTo(10);
        assertThat(result.createdAt()).isEqualTo(Instant.parse("2026-12-09T13:00:00Z"));
        verifyRequests(1);
    }

    @Test
    void shouldRetryAndUseFallbackWhenAllAttemptsFail() {
        stubStatus(503);
        assertGithubUnavailable();
        verifyRequests(MAX_ATTEMPTS);
    }

    @Test
    void shouldRetryAndReturnRepositoryOnLastAttempt() {
        stubAttempt(STARTED, aResponse().withStatus(503), "second-attempt");
        stubAttempt("second-attempt", aResponse().withStatus(503), "third-attempt");
        stubLastAttempt("third-attempt", okFromFile());

        GithubRepoResponse result = githubClient.getRepository(OWNER, REPO);

        assertThat(result.fullName()).isEqualTo(EXPECTED_FULL_NAME);
        verifyRequests(MAX_ATTEMPTS);
    }

    @Test
    void shouldNotUseFallbackWhenRepositoryNotFound() {
        stubStatus(404);
        assertRepositoryNotFound();
        verifyRequests(1);
    }

    private void stubStatus(int status) {
        wiremock.stubFor(get(urlEqualTo(PATH)).willReturn(aResponse().withStatus(status)));
    }

    private void stubSuccess() {
        wiremock.stubFor(get(urlEqualTo(PATH)).willReturn(okFromFile()));
    }

    private void stubAttempt(String currentState, ResponseDefinitionBuilder response, String nextState) {
        wiremock.stubFor(get(urlEqualTo(PATH))
                .inScenario(RETRY_SCENARIO)
                .whenScenarioStateIs(currentState)
                .willReturn(response)
                .willSetStateTo(nextState));
    }

    private void stubLastAttempt(String currentState, ResponseDefinitionBuilder response) {
        wiremock.stubFor(get(urlEqualTo(PATH))
                .inScenario(RETRY_SCENARIO)
                .whenScenarioStateIs(currentState)
                .willReturn(response));
    }

    private static ResponseDefinitionBuilder okFromFile() {
        return aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBodyFile(BODY_FILE);
    }

    private void assertGithubUnavailable() {
        assertThatThrownBy(() -> githubClient.getRepository(OWNER, REPO))
                .isInstanceOfSatisfying(GithubUnavailableException.class,
                        e -> assertThat(e.getHttpStatus()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE));
    }

    private void assertRepositoryNotFound() {
        assertThatThrownBy(() -> githubClient.getRepository(OWNER, REPO))
                .isInstanceOfSatisfying(RepositoryNotFoundException.class,
                        e -> assertThat(e.getHttpStatus()).isEqualTo(HttpStatus.NOT_FOUND));
    }

    private void verifyRequests(int expectedCount) {
        wiremock.verify(expectedCount, getRequestedFor(urlEqualTo(PATH)));
    }
}