# Calculadora con Hilos en Java

Proyecto en desarrollo de una calculadora en Java que ejecuta operaciones aritméticas de forma concurrente utilizando hilos (`Thread`).

## Objetivo
Acumular múltiples operaciones matemáticas (suma, resta, multiplicación y división) y ejecutarlas de forma paralela al cerrar la captura, soportando números negativos y manejando errores como la división entre cero.

## Avance actual (rama `dev`)
* **`OperacionThread.java`**: Clase que extiende de `Thread`. Contiene los campos de la operación (`tipoOperacion`, `num1`, `num2`, `resultado`, `error`), el método `metodoOperacion` para cargar los datos y el método `run()` con `try-catch` para realizar el cálculo o registrar el error.

## Siguiente paso
* Crear la clase `Main` para pedir las operaciones al usuario, guardarlas en una lista y ejecutarlas todas en lote.