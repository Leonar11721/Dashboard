package com.dashboard.model;

import java.math.BigDecimal;

public class DesempenoColaborador {

    private int idColaborador;
    private String nombre;
    private String equipo;

    // Montos recuperados
    private BigDecimal cash1a7;
    private BigDecimal cash8a30;
    private BigDecimal cash31a90;

    // Puntuaciones Cash
    private BigDecimal points1a7;
    private BigDecimal points8a30;
    private BigDecimal points31a90;

    // Otras métricas
    private BigDecimal ptp;
    private BigDecimal ptpPorcentaje;
    private BigDecimal kptp;

    // Resultado general
    private BigDecimal promedio;
    private int bucket;

    public DesempenoColaborador() {
    }

    public int getIdColaborador() {
        return idColaborador;
    }

    public void setIdColaborador(int idColaborador) {
        this.idColaborador = idColaborador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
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

    public BigDecimal getPtpPorcentaje() {
        return ptpPorcentaje;
    }

    public void setPtpPorcentaje(BigDecimal ptpPorcentaje) {
        this.ptpPorcentaje = ptpPorcentaje;
    }

    public BigDecimal getKptp() {
        return kptp;
    }

    public void setKptp(BigDecimal kptp) {
        this.kptp = kptp;
    }

    public BigDecimal getPromedio() {
        return promedio;
    }

    public void setPromedio(BigDecimal promedio) {
        this.promedio = promedio;
    }

    public int getBucket() {
        return bucket;
    }

    public void setBucket(int bucket) {
        this.bucket = bucket;
    }
}
