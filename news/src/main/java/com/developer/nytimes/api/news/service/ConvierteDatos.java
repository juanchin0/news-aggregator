package com.developer.nytimes.api.news.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvierteDatos implements IConvierteDatos {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {
        try {
            return objectMapper.readValue(json, clase);//Se lee ese valor del json y lo transforma en esa clase
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
