# Prototipo DSL de Reglas y Validacion en Scala 3

Prototipo practico para el Trabajo de Investigacion y Taller Practico Evaluado de Lenguajes de Programacion.

## Caracteristicas implementadas
- **Type Class (Evaluador[-R])** con instancias given y resolucion mediante summon.
- **Metodos de extension (extension)** sobre Pedido (tieneMontoMinimo, esMayorDe, estadoCupon).
- **Extractor personalizado (CuponValido.unapply)** para desestructuracion en pattern matching.
- **Constructor de politicas (politica / PoliticaBuilder)** y operador infijo +.
- **Pruebas unitarias con MUnit** (ReglasDslSpec) cubriendo casos validos, limite y erroneos.

## Ejecucion
```bash
sbt test
sbt run
```
