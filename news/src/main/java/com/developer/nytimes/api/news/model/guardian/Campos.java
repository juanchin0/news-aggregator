package com.developer.nytimes.api.news.model.guardian;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Campos(
        @JsonAlias("trailText") String descripcion,
        @JsonAlias("thumbnail") String imagenDescripcion
) {
}
