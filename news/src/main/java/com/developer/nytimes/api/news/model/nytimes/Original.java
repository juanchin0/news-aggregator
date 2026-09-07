package com.developer.nytimes.api.news.model.nytimes;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Original(
        @JsonAlias("original") String firma
) {
}
