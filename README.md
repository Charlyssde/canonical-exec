
# Technical Challenge: Java
Contexto del Proyecto

Como parte de nuestra modernización de plataforma, necesitamos un Middleware de Homologación de Inventarios. Tu misión es construir un microservicio que orqueste datos de dos proveedores externos (con formatos distintos), los estandarice en un modelo canónico.
Stack Tecnológico Requerido

    Lenguaje: Java 17
    Framework: Spring Boot 3.3.x.

Requerimientos Funcionales
## 1. Ingesta y Homologación

Debes implementar un servicio que mande a llamar estos dos servicios:

    Provider A: https://fakestoreapi.com/products

    Provider B: https://dummyjson.com/products

Reglas de Negocio para la Homologación:

    ID Único: Genera un identificador interno que evite colisiones (ej. P1_101, P2_101).

    Rating: El Provider A usa un objeto rating {rate, count}, el Provider B usa un float directo. Debes normalizar esto en un campo rating único en tu base de datos.

    Stock: El Provider B incluye stock, el Provider A no. Para el Provider A, asume un valor por defecto de 0 y márcalo en un log de auditoría.

Genera un dto canonico que pueda centralizar una respuesta considerando estos campos

    - minRating (Double)

    - maxPrice (Double)

    - minStock (Integer)

    - provider (String: "ProviderA" o "ProviderB")