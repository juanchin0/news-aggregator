package com.developer.nytimes.api.news.model.nytimes;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Titular(
        @JsonAlias("main") String principal,
        @JsonAlias("print_headline") String imprimePrincipal
) {
}
