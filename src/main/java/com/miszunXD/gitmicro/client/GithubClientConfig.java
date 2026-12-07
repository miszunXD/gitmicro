package com.miszunXD.gitmicro.client;

import feign.DefaultRetryer;
import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.TimeUnit;

public class GithubClientConfig {

    @Bean
    public Retryer retryer() {
        return new DefaultRetryer(100, TimeUnit.SECONDS.toMillis(1), 3);
    }

    @Bean
    public ErrorDecoder errorDecoder() {
        return new GithubClientDecoder();
    }
}