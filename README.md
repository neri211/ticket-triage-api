# Ticket Triage API

API REST pequeña para gestionar tickets de soporte. Proyecto de práctica para Java, Spring Boot, diseño por capas, pruebas y desarrollo asistido por IA.

## Alcance MVP

- Crear, consultar, actualizar y eliminar tickets.
- Filtrar por estado y prioridad.
- Cambiar el estado de un ticket.
- Consultar un resumen de abiertos, en progreso y resueltos.
- Validación de entradas y respuestas de error claras.
- Prueba de integración para crear y consultar tickets.

> La aplicación no integra un proveedor LLM en esta primera versión. La práctica de IA consiste en usar herramientas de asistencia durante el desarrollo, revisar sus sugerencias y verificarlas con pruebas. Una integración LLM puede añadirse como extensión opcional, sin bloquear el MVP.

## Tecnologías

Java 21, Spring Boot 3.3.5, Spring Web, Spring Data JPA, Bean Validation, H2 y JUnit 5.

## Requisitos

- JDK 21
- Maven 3.9+
- Git
- Postman (opcional)

## Ejecutar

Desde la carpeta raíz del proyecto:

```bash
mvn spring-boot:run
```

La API inicia en `http://localhost:8081`. La base H2 está en memoria y se reinicia al detener la aplicación. Consola opcional: `http://localhost:8081/h2-console` (JDBC URL `jdbc:h2:mem:ticketsdb`, usuario `sa`, contraseña vacía).

Pruebas:

```bash
mvn test
```

## Endpoints

| Método | Endpoint | Uso |
|---|---|---|
| `POST` | `/api/tickets` | Crear ticket |
| `GET` | `/api/tickets` | Listar tickets |
| `GET` | `/api/tickets?estado=ABIERTO&prioridad=ALTA` | Filtrar |
| `GET` | `/api/tickets/{id}` | Consultar uno |
| `PUT` | `/api/tickets/{id}` | Editar título, descripción y prioridad |
| `PATCH` | `/api/tickets/{id}/estado` | Cambiar estado |
| `DELETE` | `/api/tickets/{id}` | Eliminar |
| `GET` | `/api/resumen` | Totales por estado |

### Crear ticket

`POST http://localhost:8081/api/tickets`

```json
{
  "titulo": "No puedo acceder a mi cuenta",
  "descripcion": "La aplicación rechaza mi contraseña aunque la restablecí.",
  "prioridad": "ALTA"
}
```

Valores válidos de prioridad: `BAJA`, `MEDIA`, `ALTA`. Estados: `ABIERTO`, `EN_PROGRESO`, `RESUELTO`.

### Cambiar estado

`PATCH http://localhost:8081/api/tickets/1/estado`

```json
{ "estado": "EN_PROGRESO" }
```

## Desarrollo asistido por IA y validación

Durante el proyecto registra 2 o 3 ejemplos en `GUIA_IA_RESPONSABLE.md`: qué le pediste a la herramienta, qué parte aceptaste o cambiaste, qué riesgo revisaste y qué prueba ejecutaste. No pegues credenciales ni datos reales en prompts. No presentes código generado como correcto hasta entenderlo y probarlo.

## Estructura

```text
src/main/java/com/neri/tickets/
  controller/  endpoints HTTP
  dto/         contratos de request/response y validación
  exception/   errores HTTP uniformes
  model/       entidad y enums
  repository/  acceso a datos con Spring Data JPA
  service/     reglas y operaciones del negocio
src/test/      pruebas de integración
postman/       colección de peticiones
```
