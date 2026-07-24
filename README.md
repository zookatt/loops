# Tabla de multiplicar

Proyecto sencillo para generar la tabla de multiplicar de un número entero del 1 al 10.

## Objetivo

Crea una clase que tenga la responsabilidad de crear la tabla de multiplicar de un número. Dado un número entero, n, devuelva su tabla de multiplicar (del 1 al 10).
Cada múltiplo n \* i (donde 1 <= i => 10) debe imprimirse en una nueva línea en la forma: n x i = resultado. (Tabla de multiplicación)

```
Output:
5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
```

con `i` desde `1` hasta `10`.

## Qué incluye

- Clase `MultiplicationTable` que construye la tabla de multiplicar.
- Tests unitarios que validan el comportamiento y testean diferentes escenarios.

## Test Coverage

![Coverage screenshot](docs/images/test-coverage.png)

## Comentarios

- La clase principal es `MultiplicationTable`.
- `App.java` se usa solo como punto de entrada de ejemplo.
