# BestEffort - Diseño e Implementación de Estructuras de Datos

Implementación en Java de un sistema de gestión logística desarrollado para la materia Algoritmos y Estructuras de Datos.

El proyecto consiste en diseñar una estructura capaz de administrar traslados entre ciudades cumpliendo restricciones estrictas de complejidad temporal para todas las operaciones.

## Resumen

La solución mantiene simultáneamente:

- Traslados ordenados por rentabilidad.
- Traslados ordenados por antigüedad.
- Estadísticas de ganancias y pérdidas por ciudad.
- Consultas de máximo y promedio en tiempo constante.

Todas las operaciones debían cumplir complejidades temporales específicas impuestas por la consigna.

## Estructuras implementadas

Para cumplir las restricciones de complejidad se desarrollaron:

- Heap máximo para traslados más redituables.
- Heap mínimo para traslados más antiguos.
- Handlers para actualización eficiente de posiciones dentro de los heaps.
- Estructuras auxiliares para estadísticas por ciudad.
- Mantenimiento incremental de máximos y promedios globales.

Las estructuras fueron implementadas desde cero sin utilizar PriorityQueue ni otras estructuras equivalentes de la biblioteca estándar.

## Complejidades

| Operación | Complejidad |
|------------|------------|
| Registrar traslados | O(k log T) |
| Despachar más redituables | O(n(log T + log C)) |
| Despachar más antiguos | O(n(log T + log C)) |
| Ciudad con mayor superávit | O(1) |
| Ciudades con mayor ganancia | O(1) |
| Ciudades con mayor pérdida | O(1) |
| Ganancia promedio global | O(1) |

## Conceptos aplicados

- Heaps
- Estructuras de prioridad
- Diseño de estructuras de datos
- Programación orientada a objetos
- Análisis de complejidad algorítmica
- Actualización eficiente de estructuras
- Estadísticas en tiempo constante

## Contexto académico

Trabajo práctico realizado para la materia Algoritmos y Estructuras de Datos (UBA).

La consigna original puede consultarse en el pdf llamado enunciado
