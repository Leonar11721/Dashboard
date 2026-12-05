package com.dashboard.model;

import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.*;

public class ResumenBucketTest {

    @Test
    public void testAsignarYObtenerBucket() {
        ResumenBucket resumen = new ResumenBucket();

        resumen.setBucket(5);

        assertEquals(5, resumen.getBucket());
    }

    @Test
    public void testAsignarYObtenerCantidadColaboradores() {
        ResumenBucket resumen = new ResumenBucket();

        resumen.setCantidadColaboradores(8);

        assertEquals(8, resumen.getCantidadColaboradores());
    }

    @Test
    public void testAsignarYObtenerPromedio() {
        ResumenBucket resumen = new ResumenBucket();
        BigDecimal promedio = new BigDecimal("87.50");

        resumen.setPromedio(promedio);

        assertEquals(promedio, resumen.getPromedio());
    }
}
