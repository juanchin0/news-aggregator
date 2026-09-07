package com.developer.nytimes.api.news.model.nytimes;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DatosNoticesNYTimes(
        @JsonAlias("status") String estatus,
        @JsonAlias("copyright") String derechosDeAutor,
        @JsonAlias("response") Respuesta respuesta
) {
}
