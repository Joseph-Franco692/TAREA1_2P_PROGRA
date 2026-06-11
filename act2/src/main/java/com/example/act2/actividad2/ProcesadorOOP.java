package com.example.act2.actividad2;

import java.util.ArrayList;
import java.util.List;

public class ProcesadorOOP {

    interface Filtro {
        boolean aplica(Producto p);
    }

    interface Transformador {
        String transforma(Producto p);
    }

    public List<String> procesar(List<Producto> productos,
                                 Filtro f,
                                 Transformador t) {
        List<String> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (f.aplica(p)) {
                resultado.add(t.transforma(p));
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        ProcesadorOOP proc = new ProcesadorOOP();
        List<Producto> lista = List.of(
                new Producto("Laptop", 1200),
                new Producto("Mouse", 25),
                new Producto("Monitor", 350)
        );

        // Uso con clases anónimas
        List<String> caros = proc.procesar(lista,
                new Filtro() {
                    public boolean aplica(Producto p) { return p.precio() > 100; }
                },
                new Transformador() {
                    public String transforma(Producto p) { return p.nombre().toUpperCase(); }
                }
        );
        System.out.println(caros);
    }
}

