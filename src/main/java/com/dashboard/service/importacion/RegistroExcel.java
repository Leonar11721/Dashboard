package com.dashboard.service.importacion;

import java.math.BigDecimal;

public class RegistroExcel {

    private String nombre;

    private BigDecimal cash1a7;
    private BigDecimal cash8a30;
    private BigDecimal cash31a90;

    private BigDecimal points1a7;
    private BigDecimal points8a30;
    private BigDecimal points31a90;

    private BigDecimal ptp;
    private BigDecimal kptp;
    private BigDecimal ptpPorcentaje;

    private BigDecimal points;
    private Integer bucket;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getCash1a7() {
        return cash1a7;
    }

    public void setCash1a7(BigDecimal cash1a7) {
        this.cash1a7 = cash1a7;
    }

    public BigDecimal getCash8a30() {
        return cash8a30;
    }

    public void setCash8a30(BigDecimal cash8a30) {
        this.cash8a30 = cash8a30;
    }

    public BigDecimal getCash31a90() {
        return cash31a90;
    }

    public void setCash31a90(BigDecimal cash31a90) {
        this.cash31a90 = cash31a90;
    }

    public BigDecimal getPoints1a7() {
        return points1a7;
    }

    public void setPoints1a7(BigDecimal points1a7) {
        this.points1a7 = points1a7;
    }

    public BigDecimal getPoints8a30() {
        return points8a30;
    }

    public void setPoints8a30(BigDecimal points8a30) {
        this.points8a30 = points8a30;
    }

    public BigDecimal getPoints31a90() {
        return points31a90;
    }

    public void setPoints31a90(BigDecimal points31a90) {
        this.points31a90 = points31a90;
    }

    public BigDecimal getPtp() {
        return ptp;
    }

    public void setPtp(BigDecimal ptp) {
        this.ptp = ptp;
    }

    public BigDecimal getKptp() {
        return kptp;
    }

    public void setKptp(BigDecimal kptp) {
        this.kptp = kptp;
    }

    public BigDecimal getPtpPorcentaje() {
        return ptpPorcentaje;
    }

    public void setPtpPorcentaje(BigDecimal ptpPorcentaje) {
        this.ptpPorcentaje = ptpPorcentaje;
    }

    public BigDecimal getPoints() {
        return points;
    }

    public void setPoints(BigDecimal points) {
        this.points = points;
    }

    public Integer getBucket() {
        return bucket;
    }

    public void setBucket(Integer bucket) {
        this.bucket = bucket;
    }
}
