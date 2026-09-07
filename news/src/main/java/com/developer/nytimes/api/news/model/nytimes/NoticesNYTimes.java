package com.developer.nytimes.api.news.model.nytimes;

import java.util.List;

public class NoticesNYTimes {
    private String estatus;
    private String derechosDeAutor;
    private Respuesta respuesta;

    public NoticesNYTimes(DatosNoticesNYTimes datosNoticesNYTimes) {
        this.estatus = datosNoticesNYTimes.estatus();
        this.derechosDeAutor = datosNoticesNYTimes.derechosDeAutor();
        this.respuesta = datosNoticesNYTimes.respuesta();
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getDerechosDeAutor() {
        return derechosDeAutor;
    }

    public void setDerechosDeAutor(String derechosDeAutor) {
        this.derechosDeAutor = derechosDeAutor;
    }

    public List<Documentos> getDocumentos() {
        return respuesta.documentos();
    }

    public void setRespuesta(Respuesta respuesta) {
        this.respuesta = respuesta;
    }

    @Override
    public String toString() {
        return
                "estatus='" + estatus + '\'' +
                        ", derechosDeAutor='" + derechosDeAutor + '\'' +
                        ", respuesta=" + respuesta;
    }
}
