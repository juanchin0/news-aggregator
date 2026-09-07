package com.developer.nytimes.api.news.model.guardian;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ResultadoTGuardian(
        @JsonAlias("webTitle") String titulo,
        @JsonAlias("webUrl") String url,
        @JsonAlias("fields") Campos campos,
        @JsonAlias("type") String tipoArticulo,
        @JsonAlias("tags") List<Etiquetas> etiquetas,
        @JsonAlias("webPublicationDate") String fechaPublicacion
) {
}