package com.developer.nytimes.api.news.model.guardian;

import java.util.List;

public class NoticesTGuardian {
    private RespuestaTGuardian respuestaTGuardian;
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public NoticesTGuardian(DatosTGuardian datosNoticesTGuardian) {
        this.respuestaTGuardian = datosNoticesTGuardian.respuestaTGuardian();
        this.status = datosNoticesTGuardian.respuestaTGuardian().estatus();
    }

    public List<ResultadoTGuardian> getResultadoTGuardian() {
        return respuestaTGuardian.resultados();
    }

    public void setRespuestaTGuardian(RespuestaTGuardian respuestaTGuardian) {
        this.respuestaTGuardian = respuestaTGuardian;
    }

    @Override
    public String toString() {
        return
                "respuestaTGuardian=" + respuestaTGuardian +
                        ", status='" + status;
    }
}
