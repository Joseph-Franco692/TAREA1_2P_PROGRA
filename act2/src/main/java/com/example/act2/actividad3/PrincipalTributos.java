package com.example.act2.actividad3;

import java.util.List;

public class PrincipalTributos {
    public static void main(String[] args) {

        // =========================================================================
        // IMPLEMENTACIÓN DE COMPORTAMIENTOS MEDIANTE EXPRESIONES LAMBDA
        // =========================================================================

        // 1. Lambda para el IVA del 15%
        // Expresión en una sola línea (sintaxis implícita): multiplica directamente el monto por la tasa recibida.
        CalculadoraTributo iva15 = (monto, tasa) -> monto * tasa;

        // 2. Lambda para la Retención en la Fuente del 2%
        // Sigue la misma estructura matemática directa e inmutable.
        CalculadoraTributo retencion2 = (monto, tasa) -> monto * tasa;

        // 3. Lambda para un Impuesto Variable (utilizando un bloque completo de código con llaves)
        // Recibe los dos parámetros y evalúa una regla de negocio condicional:
        // Si el monto de la factura supera los $1000, se penaliza aplicando un recargo extra del 5% (+0.05) a la tasa base.
        CalculadoraTributo impuestoVariable = (monto, tasa) -> {
            if (monto > 1000) {
                return monto * (tasa + 0.05); // Aplica recargo por monto alto
            }
            return monto * tasa; // Aplica la tasa normal
        };

        // =========================================================================
        // CONFIGURACIÓN DE DATOS DE ENTRADA (5 Facturas)
        // =========================================================================
        // Creamos una lista inmutable de montos base para simular las facturas del sistema.
        List<Double> facturas = List.of(150.0, 1200.0, 450.0, 2500.0, 85.0);

        // =========================================================================
        // PROCESAMIENTO DINÁMICO Y SALIDA POR CONSOLA
        // =========================================================================
        System.out.println("=================================================");
        System.out.println("   REPORTE DE CÁLCULO DE TRIBUTOS (ACTIVIDAD 3)  ");
        System.out.println("=================================================");

        // Recorremos secuencialmente la lista de facturas
        for (double monto : facturas) {
            System.out.printf("Factura Base Evaluada: $%.2f%n", monto);

            // Invocamos la ejecución de la primera lambda pasando el monto actual y el 15% (0.15)
            double valorIva = iva15.calcular(monto, 0.15);

            // Invocamos la segunda lambda pasando el monto actual y el 2% de retención (0.02)
            double valorRetencion = retencion2.calcular(monto, 0.02);

            // Invocamos la tercera lambda pasando una tasa base del 10% (0.10) para comprobar la variación por montos altos
            double valorVariable = impuestoVariable.calcular(monto, 0.10);

            // Imprimimos los resultados con formato a dos decimales para presentación financiera
            System.out.printf("  -> IVA Calculado (15%%): $%.2f%n", valorIva);
            System.out.printf("  -> Retención Aplicada (2%%): $%.2f%n", valorRetencion);
            System.out.printf("  -> Impuesto Variable (Base 10%%): $%.2f%n", valorVariable);
            System.out.println("-------------------------------------------------");
        }
    }
}