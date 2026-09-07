package com.developer.nytimes.api.news.service;

public interface IConvierteDatos {
    //Usamos el tipo de dato T genérico por que sabemos que nos va retornar
    <T> T obtenerDatos(String json, Class<T> clase);//Necesitamos pasar también una clase genérica
}
