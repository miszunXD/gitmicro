package com.miszunXD.gitmicro.client;

import com.github.tomakehurst.wiremock.WireMockServer;
import feign.RetryableException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;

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

    private static final String PATH = "/repos/owner/repo";
    private static final String BODY_FILE = "repos/repo.json";

    @InjectWireMock("github")
    WireMockServer wiremock;

    @Autowired
    GithubClient githubClient;

    @BeforeEach
    void reset() {
        wiremock.resetAll();
    }

    @Test
    void shouldReturnRepository() {
        wiremock.stubFor(get(urlEqualTo(PATH))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile(BODY_FILE)));

        GithubRepoResponse result = githubClient.getRepository("owner", "repo");

        assertThat(result.fullName()).isEqualTo("owner/repo");
        assertThat(result.description()).isEqualTo("test test test");
        assertThat(result.cloneUrl()).isEqualTo("https://github.com/owner/repo.git");
        assertThat(result.stars()).isEqualTo(10);
        wiremock.verify(1, getRequestedFor(urlEqualTo(PATH)));
    }

    @Test
    void shouldRetryAndFailWhenAllAttemptsFail() {
        wiremock.stubFor(get(urlEqualTo(PATH))
                .willReturn(aResponse().withStatus(503)));

        assertThatThrownBy(() -> githubClient.getRepository("owner", "repo"))
                .isInstanceOf(RetryableException.class);
        wiremock.verify(3, getRequestedFor(urlEqualTo(PATH)));
    }

    @Test
    void shouldRetryAndSucceedOnLastAttempt() {
        wiremock.stubFor(get(urlEqualTo(PATH)).inScenario("retry")
                .whenScenarioStateIs(STARTED)
                .willReturn(aResponse().withStatus(503))
                .willSetStateTo("second-attempt"));
        wiremock.stubFor(get(urlEqualTo(PATH)).inScenario("retry")
                .whenScenarioStateIs("second-attempt")
                .willReturn(aResponse().withStatus(503))
                .willSetStateTo("third-attempt"));
        wiremock.stubFor(get(urlEqualTo(PATH)).inScenario("retry")
                .whenScenarioStateIs("third-attempt")
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile(BODY_FILE)));

        GithubRepoResponse result = githubClient.getRepository("owner", "repo");

        assertThat(result.fullName()).isEqualTo("owner/repo");
        wiremock.verify(3, getRequestedFor(urlEqualTo(PATH)));
    }
}
