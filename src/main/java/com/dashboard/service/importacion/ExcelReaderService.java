package com.dashboard.service.importacion;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReaderService {

    private static final String NOMBRE_HOJA = "Ranking General";

    private static final List<String> ENCABEZADOS_REQUERIDOS =
            Arrays.asList(
                    "Nombre",
                    "Cash 1 a 7",
                    "Cash 8 a 30",
                    "Cash 31 a 90",
                    "Points 1 a 7",
                    "Points 8 a 30",
                    "Points 31 a 90",
                    "PTP",
                    "KPTP%",
                    "PTP%",
                    "Points",
                    "Bucket"
            );

    public List<String> validarEstructura(InputStream archivo)
            throws IOException {

        List<String> errores = new ArrayList<>();

        try (Workbook workbook = WorkbookFactory.create(archivo)) {

            Sheet hoja = workbook.getSheet(NOMBRE_HOJA);

            if (hoja == null) {
                errores.add("No se encontró la hoja: " + NOMBRE_HOJA);
                return errores;
            }

            Row encabezados = hoja.getRow(0);

            if (encabezados == null) {
                errores.add("El archivo no contiene encabezados.");
                return errores;
            }

            DataFormatter formatter = new DataFormatter();

            for (int i = 0; i < ENCABEZADOS_REQUERIDOS.size(); i++) {

                String esperado = ENCABEZADOS_REQUERIDOS.get(i);

                String encontrado = formatter.formatCellValue(
                        encabezados.getCell(i + 1)
                ).trim();

                if (!esperado.equalsIgnoreCase(encontrado)) {

                    errores.add(
                            "Columna incorrecta en la posición "
                            + (i + 2)
                            + ". Se esperaba: "
                            + esperado
                            + ", pero se encontró: "
                            + encontrado
                    );
                }
            }
        }

        return errores;
    }

    public List<RegistroExcel> leerRegistros(InputStream archivo)
            throws IOException {

        List<RegistroExcel> registros = new ArrayList<>();

        try (Workbook workbook = WorkbookFactory.create(archivo)) {

            Sheet hoja = workbook.getSheet(NOMBRE_HOJA);

            if (hoja == null) {
                throw new IOException(
                        "No se encontró la hoja " + NOMBRE_HOJA
                );
            }

            FormulaEvaluator evaluador =
                    workbook.getCreationHelper()
                            .createFormulaEvaluator();

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {

                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }

                String nombre = formatter.formatCellValue(
                        fila.getCell(1)
                ).trim();

                if (nombre.isEmpty()
                        || nombre.equalsIgnoreCase("Promedio Equipo")) {
                    continue;
                }

                try {

                    RegistroExcel registro = new RegistroExcel();

                    registro.setNombre(nombre);

                    registro.setCash1a7(
                            obtenerDecimal(fila.getCell(2), evaluador)
                    );

                    registro.setCash8a30(
                            obtenerDecimal(fila.getCell(3), evaluador)
                    );

                    registro.setCash31a90(
                            obtenerDecimal(fila.getCell(4), evaluador)
                    );

                    registro.setPoints1a7(
                            obtenerDecimal(fila.getCell(5), evaluador)
                    );

                    registro.setPoints8a30(
                            obtenerDecimal(fila.getCell(6), evaluador)
                    );

                    registro.setPoints31a90(
                            obtenerDecimal(fila.getCell(7), evaluador)
                    );

                    registro.setPtp(
                            obtenerDecimal(fila.getCell(8), evaluador)
                    );

                    registro.setKptp(
                            obtenerDecimal(fila.getCell(9), evaluador)
                    );

                    registro.setPtpPorcentaje(
                            obtenerDecimal(fila.getCell(10), evaluador)
                    );

                    registro.setPoints(
                            obtenerDecimal(fila.getCell(11), evaluador)
                    );

                    registro.setBucket(
                            obtenerEntero(fila.getCell(12), evaluador)
                    );

                    registros.add(registro);

                } catch (Exception e) {

                    throw new IOException(
                            "Error al leer la fila " + (i + 1)
                            + " del Excel: " + e.getMessage(),
                            e
                    );
                }
            }
        }

        return registros;
    }

    private BigDecimal obtenerDecimal(
            Cell celda,
            FormulaEvaluator evaluador) throws IOException {

        if (celda == null) {
            throw new IOException("Se encontró una celda vacía.");
        }

        CellValue valor = evaluador.evaluate(celda);

        if (valor == null) {
            throw new IOException(
                    "No se pudo obtener el valor de la celda."
            );
        }

        BigDecimal resultado;

        switch (valor.getCellType()) {

            case NUMERIC:
                resultado = BigDecimal.valueOf(valor.getNumberValue());
                break;

            case STRING:
                try {
                    resultado = new BigDecimal(
                            valor.getStringValue().trim()
                    );
                } catch (NumberFormatException e) {
                    throw new IOException("Valor numérico inválido.");
                }
                break;

            default:
                throw new IOException(
                        "La celda no contiene un número válido."
                );
        }

        return resultado.setScale(2, RoundingMode.HALF_UP);
    }

    private Integer obtenerEntero(
            Cell celda,
            FormulaEvaluator evaluador) throws IOException {

        BigDecimal valor = obtenerDecimal(celda, evaluador);

        try {
            return valor.intValueExact();
        } catch (ArithmeticException e) {
            throw new IOException(
                    "El bucket debe ser un número entero."
            );
        }
    }
}
