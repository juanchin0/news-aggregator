package com.developer.nytimes.api.news.model.guardian;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DatosTGuardian(
        @JsonAlias("response") RespuestaTGuardian respuestaTGuardian
) {
}
