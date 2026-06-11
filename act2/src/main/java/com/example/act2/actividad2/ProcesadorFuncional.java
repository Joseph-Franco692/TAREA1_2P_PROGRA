package com.example.act2.actividad2;


import java.util.ArrayList;
import java.util.List;
// 1. IMPORTACIÓN DE INTERFACES ESTÁNDAR
// Importamos Predicate y Function del paquete nativo de Java para sustituir las interfaces personalizadas.
import java.util.function.Function;
import java.util.function.Predicate;
public class ProcesadorFuncional {
    /**
     * 2. REFACTORIZACIÓN DEL MÉTODO PROCESAR
     * Cambiamos los parámetros del método original:
     * - 'Filtro f' se sustituye por 'Predicate<Producto> filtro'
     * - 'Transformador t' se sustituye por 'Function<Producto, String> transformador'
     * * JUSTIFICACIÓN DE SELECCIÓN:
     * - Elección de Predicate: Elegido porque la lógica original de 'Filtro' requería recibir un objeto
     * (Producto) y evaluar una condición que retorna obligatoriamente un booleano (true/false).
     * - Elección de Function: Elegido porque la lógica original de 'Transformador' requería recibir un objeto
     * de un tipo (Producto) y mapearlo/transformarlo a un tipo diferente de salida (String).
     */
    public List<String> procesar(List<Producto> productos,
                                 Predicate<Producto> filtro,
                                 Function<Producto, String> transformador) {

        // Inicializamos la lista donde guardaremos los Strings resultantes
        List<String> resultado = new ArrayList<>();

        // Bucle tradicional para iterar por cada elemento de la colección de productos
        for (Producto p : productos) {

            /* * 3. EVALUACIÓN Y TRANSFORMACIÓN FUNCIONAL
             * - Cambiamos 'f.aplica(p)' por 'filtro.test(p)'. El método abstracto de Predicate es '.test()'.
             * - Cambiamos 't.transforma(p)' por 'transformador.apply(p)'. El método abstracto de Function es '.apply()'.
             */
            if (filtro.test(p)) {
                resultado.add(transformador.apply(p));
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        // Instanciamos el procesador para ejecutar los métodos dinámicos
        ProcesadorFuncional proc = new ProcesadorFuncional();

        // Creamos una lista inmutable de productos para las pruebas usando la estructura de Record
        List<Producto> lista = List.of(
                new Producto("Laptop", 1200),
                new Producto("Mouse", 25),
                new Producto("Monitor", 350)
        );

        /*
         * 4. CASO DE USO 1: EXPRESIONES LAMBDA PURAS (Sustitución de Clases Anónimas)
         * Reemplazamos la sintaxis verbosa de 'new Filtro()...' por expresiones funcionales compactas.
         * * - Primera Lambda (Filtro): p -> p.precio() > 100
         * Recibe un producto 'p', evalúa si cuesta más de 100 y devuelve automáticamente un boolean.
         * * - Segunda Lambda (Transformador): p -> p.nombre().toUpperCase()
         * Recibe un producto 'p', extrae el nombre y lo muta a mayúsculas devolviendo un String.
         */
        List<String> caros = proc.procesar(lista,
                p -> p.precio() > 100,
                p -> p.nombre().toUpperCase()
        );
        System.out.println("Productos caros (En mayúsculas): " + caros);

        /*
         * 5. CASO DE USO 2: REFERENCIA A MÉTODO (Method Reference usando ::)
         * Requisito adicional de la guía académica.
         * * - Filtro (Lambda): p -> p.precio() < 50
         * Buscamos productos económicos (como el Mouse).
         * * - Transformador (Method Reference): Producto::nombre
         * En lugar de escribir la lambda explícita 'p -> p.nombre()', usamos el operador '::'.
         * Esto le dice a Java: "Llama de forma directa al método de lectura de datos 'nombre()'
         * de la clase Producto por cada elemento procesado". Es más limpio y legible.
         */
        List<String> baratos = proc.procesar(lista,
                p -> p.precio() < 50,
                Producto::nombre
        );
        System.out.println("Productos baratos (Nombres originales): " + baratos);
    }
}
