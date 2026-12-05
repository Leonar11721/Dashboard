package com.dashboard.model;

import java.math.BigDecimal;

public class ResumenBucket {

    private int bucket;
    private int cantidadColaboradores;
    private BigDecimal promedio;

    public int getBucket() {
        return bucket;
    }

    public void setBucket(int bucket) {
        this.bucket = bucket;
    }

    public int getCantidadColaboradores() {
        return cantidadColaboradores;
    }

    public void setCantidadColaboradores(int cantidadColaboradores) {
        this.cantidadColaboradores = cantidadColaboradores;
    }

    public BigDecimal getPromedio() {
        return promedio;
    }

    public void setPromedio(BigDecimal promedio) {
        this.promedio = promedio;
    }
}
