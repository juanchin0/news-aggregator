package com.developer.nytimes.api.news.model.nytimes;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Documentos(
        @JsonAlias("abstract") String descripcion,
        @JsonAlias("byline") Original original,
        @JsonAlias("document_type") String tipoDelDocumento,
        @JsonAlias("headline") Titular titular,
        @JsonAlias("web_url") String webURL,
        @JsonAlias("pub_date") String fechaPublicacion

) {}
