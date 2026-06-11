# Tarea 1: Taller - El Arquitecto del Pipeline (Programación Funcional)

Este repositorio contiene el desarrollo práctico de la **Unidad 2**, enfocado en la transición del paradigma Orientado a Objetos (POO) tradicional hacia el **Paradigma Funcional** en Java. El dominio de estos conceptos (expresiones lambda, interfaces funcionales y composición de funciones) es indispensable para el trabajo avanzado con Streams API y programación reactiva en entornos modernos con **Spring Boot**.

---

## 	Estructura del Proyecto

El proyecto ha sido desarrollado utilizando **Maven** y se encuentra estrictamente modularizado en paquetes independientes para cumplir con los requerimientos de la rúbrica:

```text
src/main/java/com/example/act2/
│
├── actividad2/
│   ├── Producto.java            <-- Entidad de datos inmutable (Record)
│   ├── ProcesadorOOP.java       <-- Código base heredado tradicional
│   └── ProcesadorFuncional.java <-- Código refactorizado con Lambdas y Predicate/Function
│
├── actividad3/
│   ├── CalculadoraTributo.java  <-- Interfaz funcional personalizada (@FunctionalInterface)
│   └── PrincipalTributos.java   <-- Implementaciones de IVA, Retención e Impuesto Variable
│
└── actividad4/
    └── PipelineNombres.java     <-- Pipeline de strings usando andThen() y compose()