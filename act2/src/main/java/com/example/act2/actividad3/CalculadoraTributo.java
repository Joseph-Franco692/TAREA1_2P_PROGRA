package com.example.act2.actividad3;
/**
 * Interfaz Funcional personalizada para el cálculo de obligaciones tributarias.
 * La anotación @FunctionalInterface garantiza que exista un único método abstracto (SAM),
 * permitiendo que su comportamiento sea implementado de forma dinámica mediante expresiones lambda.
 */
@FunctionalInterface
public interface CalculadoraTributo {

    /**
     * Método abstracto único para calcular un impuesto específico.
     * * @param monto El valor base económico de la factura sobre el cual se aplicará el tributo.
     * @param tasa  El porcentaje impositivo expresado en formato decimal (ej: 0.15 para el 15%).
     * @return El valor calculado del impuesto resultante.
     */
    double calcular(double monto, double tasa);
}