package com.developer.nytimes.api.news.model.guardian;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Etiquetas(
        @JsonAlias("webTitle") String firma
) {
}
