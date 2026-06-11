package com.example.act2.actividad4;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class PipelineNombres {
    public static void main(String[] args) {

        // --- CONFIGURACIÓN DE DATOS DE ENTRADA ---
        // Lista de nombres con espacios extras y mayúsculas desordenadas (inconsistentes)
        List<String> nombresSucios = List.of("  mArIa  ", " jUAN  ", "pEdRo   ", "  aNA");

        // =========================================================================
        // 1. DEFINICIÓN DE OPERACIONES ATÓMICAS (FUNCIONES INDIVIDUALES)
        // =========================================================================

        // Operación 1: Eliminar espacios al inicio y al final (.trim())
        Function<String, String> trim = s -> s.trim();

        // Operación 2: Convertir toda la cadena a minúsculas
        Function<String, String> toLowerCase = s -> s.toLowerCase();

        // Operación 3: Capitalizar la primera letra
        // Toma el primer carácter (posición 0 a 1), lo hace mayúscula y le concatena el resto de la cadena desde la posición 1.
        Function<String, String> capitalize = s -> s.substring(0, 1).toUpperCase() + s.substring(1);

        // Operación 4: Anteponer el prefijo de cortesía "Sr./Sra. "
        Function<String, String> addPrefix = s -> "Sr./Sra. " + s;

        // =========================================================================
        // 2. CONSTRUCCIÓN DE PIPELINES CON DIFERENTES ÓRDENES DE COMPOSICIÓN
        // =========================================================================

        /* * PIPELINE A: Orden Lógico Correcto (Uso de andThen)
         * El flujo de datos es secuencial de izquierda a derecha de forma intuitiva:
         * 1. Quita espacios -> 2. Pasa a minúsculas -> 3. Capitaliza -> 4. Agrega el prefijo.
         */
        Function<String, String> pipelineLineal = trim
                .andThen(toLowerCase)
                .andThen(capitalize)
                .andThen(addPrefix);

        /* * PIPELINE B: Orden Lógico Equivalente (Uso de compose)
         * El método '.compose()' evalúa de adentro hacia afuera (de derecha a izquierda).
         * Aquí se ejecuta primero 'trim', el resultado va a 'toLowerCase', luego a 'capitalize' y al final 'addPrefix'.
         * Producirá el mismo resultado que el Pipeline A.
         */
        Function<String, String> pipelineConCompose = addPrefix
                .compose(capitalize
                        .compose(toLowerCase
                                .compose(trim)));

        /* * PIPELINE C: Orden Alterado (Demostración de cambio de comportamiento)
         * ¿Qué pasa si agregamos el prefijo ANTES de limpiar el texto y formatearlo?
         * 1. Agrega prefijo -> 2. Pasa todo a minúsculas -> 3. Remueve espacios.
         */
        Function<String, String> pipelineAlterado = addPrefix
                .andThen(toLowerCase)
                .andThen(trim);

        // =========================================================================
        // 3. PROCESAMIENTO Y DEMOSTRACIÓN EN CONSOLA
        // =========================================================================
        System.out.println("=================================================");
        System.out.println("   COMPOSICIÓN DE FUNCIONES (ACTIVIDAD 4)        ");
        System.out.println("=================================================");
        System.out.println("Lista Original: " + nombresSucios);
        System.out.println("-------------------------------------------------");

        System.out.println("ORDEN A (andThen - Secuencial Lógico):");
        ejecutarPipeline(nombresSucios, pipelineLineal);
        System.out.println("-------------------------------------------------");

        System.out.println("ORDEN B (compose - Invertido Estructural):");
        ejecutarPipeline(nombresSucios, pipelineConCompose);
        System.out.println("-------------------------------------------------");

        System.out.println("ORDEN C (Alterado - Mal Comportamiento):");
        ejecutarPipeline(nombresSucios, pipelineAlterado);
        System.out.println("=================================================");
    }

    /**
     * Método utilitario de orden superior que aplica un pipeline funcional sobre una lista de textos.
     */
    private static void ejecutarPipeline(List<String> lista, Function<String, String> pipeline) {
        List<String> resultados = new ArrayList<>();
        for (String nombre : lista) {
            // Aplicamos todo el conjunto de transformaciones encadenadas usando un único '.apply()'
            resultados.add(pipeline.apply(nombre));
        }
        System.out.println(resultados);
    }
}