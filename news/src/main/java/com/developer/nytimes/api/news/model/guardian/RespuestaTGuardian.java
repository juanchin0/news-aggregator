package com.developer.nytimes.api.news.model.guardian;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RespuestaTGuardian(
        @JsonAlias("status") String estatus,
        @JsonAlias("userTier") String usuario,
        @JsonAlias("total") int total,
        @JsonAlias("results") List<ResultadoTGuardian> resultados
) {}
