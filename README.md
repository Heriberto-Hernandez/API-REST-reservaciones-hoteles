# Sistema de Gestión de Reservas Hoteleras — API REST (Spring Boot 3)

API RESTful desarrollada con **Java, Maven y Spring Boot 3** para la administración integral de reservas hoteleras, clientes y habitaciones, implementando seguridad, caché en memoria, validación de datos, documentación interactiva y pruebas unitarias.

---

## Arquitectura y Decisiones de Diseño

El proyecto está estructurado bajo una **arquitectura en capas (Controller → Service → Repository → Model)** para desacoplar la exposición HTTP de la lógica de negocio y la persistencia:

* **Persistencia en Memoria (`H2` + `Spring Data JPA`):** Se eligió H2 para facilitar la ejecución inmediata sin dependencias externas, mapeando las relaciones `1:N` entre **Cliente → Reserva** y **Habitación → Reserva**, con cálculo automático del costo total de estancia según fechas y tarifa por noche.
* **Validación e Integridad (`Bean Validation`):** Uso de anotaciones de validación en DTOs/Entidades para garantizar formatos válidos de correo, fechas coherentes (`fechaFin` posterior a `fechaInicio`) y disponibilidad.
* **Manejo Global de Excepciones (`@ControllerAdvice`):** Centralización de errores (recursos no encontrados, validaciones fallidas, conflictos de reserva) devolviendo respuestas HTTP estandarizadas y legibles.
* **Seguridad (`Spring Security`):** Protección de endpoints mediante autenticación configurada en Spring Security.
* **Optimización de Lecturas (`Spring Cache`):** Implementación de caché en memoria para acelerar consultas frecuentes de habitaciones, clientes y reservas.
* **Documentación Interactiva (`Swagger / OpenAPI`):** Integración de Springdoc OpenAPI para probar y explorar los contratos de la API desde el navegador.

---

## Modelo de Datos (Entidades Principales)

* **Cliente (`clientes`):** `idCliente`, `nombre`, `apellido`, `email`, `telefono`, `fechaRegistro`.
* **Habitación (`habitaciones`):** `idHabitacion`, `numero`, `tipo` (Individual, Doble, Suite), `descripcion`, `capacidad`, `precioPorNoche`.
* **Reserva (`reservas`):** `idReserva`, `cliente` (FK), `habitacion` (FK), `fechaInicio`, `fechaFin`, `total` (calculado), `estado` (Pendiente, Confirmada, Cancelada).

---

## Stack Tecnológico

* **Lenguaje y Build:** Java 17+, Maven
* **Framework:** Spring Boot 3 (Web, Data JPA, Security, Validation, Cache)
* **Base de Datos:** H2 Database (en memoria)
* **Documentación:** Swagger UI / OpenAPI 3
* **Testing:** JUnit 5 & Mockito

---

## Cómo Ejecutar el Proyecto

1. **Clonar el repositorio:**
