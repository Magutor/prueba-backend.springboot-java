# Loans API

## Descripción del proyecto

Este proyecto es una **API REST simple** para gestionar solicitudes de préstamos personales.  
Permite a los clientes crear préstamos, a los gestores consultar y modificar su estado, y al sistema consultar el historial de solicitudes.

El proyecto está desarrollado en **Java 11** con **Spring Boot** y **Maven**, utilizando almacenamiento en memoria (`HashMap`) sin base de datos.

La arquitectura sigue el patrón **MVC en capas**:

- **model** → clases que representan los datos (`LoanRequest`)
- **repository** → capa de datos en memoria (`LoanRepository`)
- **service** → lógica de negocio y reglas de estado (`LoanService`)
- **controller** → endpoints REST (`LoanController`)

---

## Estructura del proyecto

src/main/java/com/pruebabackend/loans
├── controller
│ └── LoanController.java
├── service
│ └── LoanService.java
├── repository
│ └── LoanRepository.java
├── model
│ └── LoanRequest.java
└── LoansApplication.java

## Tecnologías utilizadas

- Java 11
- Spring Boot 2.7.x o 3.x
- Maven
- Postman (para probar la API)
- Lombok (opcional, no utilizado en este ejemplo)

---

## Endpoints de la API

| Método | Endpoint | Descripción |
|--------|---------|------------|
| POST | `/api/loans` | Crear un nuevo préstamo |
| GET | `/api/loans` | Listar todos los préstamos |
| GET | `/api/loans/{id}` | Consultar un préstamo por ID |
| PATCH | `/api/loans/{id}/status?status={ESTADO}` | Cambiar el estado de un préstamo |

**Estados válidos:**  
- PENDING → APPROVED o REJECTED  
- APPROVED → CANCELLED  

---

## Ejemplos de uso con Postman

1️⃣ Crear un préstamo

- POST `http://localhost:8081/api/loans`  
- Body (raw JSON):

{
    "name": "Juan Pérez",
    "amount": 5000,
    "currency": "EUR",
    "documentId": "12345678A",
    "creationDate": "2026-01-08"
}
Response:
{
    "id": 1,
    "name": "Juan Pérez",
    "amount": 5000,
    "currency": "EUR",
    "documentId": "12345678A",
    "creationDate": "2026-01-08",
    "status": "PENDING"
}

2️⃣ Listar todos los préstamos
Request: GET http://localhost:8081/api/loans

Response:
[
    {
        "id": 1,
        "name": "Juan Pérez",
        "amount": 5000,
        "currency": "EUR",
        "documentId": "12345678A",
        "creationDate": "2026-01-08",
        "status": "PENDING"
    }
]

3️⃣ Consultar un préstamo por ID
Request: GET http://localhost:8081/api/loans/1

Response:
{
    "id": 1,
    "name": "Juan Pérez",
    "amount": 5000,
    "currency": "EUR",
    "documentId": "12345678A",
    "creationDate": "2026-01-08",
    "status": "PENDING"
}

4️⃣ Cambiar el estado de un préstamo
Request: PATCH http://localhost:8081/api/loans/1/status?status=APPROVED

Response:
{
    "id": 1,
    "name": "Juan Pérez",
    "amount": 5000,
    "currency": "EUR",
    "documentId": "12345678A",
    "creationDate": "2026-01-08",
    "status": "APPROVED"
}
Si se intenta un cambio inválido (por ejemplo PENDING → CANCELLED) devuelve 400 Bad Request.

Cómo ejecutar el proyecto
Clonar el repositorio:

git clone https://github.com/Magutor/prueba-backend.springboot-java.git
La API queda disponible en http://localhost:8081

Decisiones técnicas y aprendizajes
- Se eligió Spring Boot por su facilidad para crear APIs REST.

- Se usa almacenamiento en memoria para simplificar y cumplir el enunciado.

- Se siguió una arquitectura en capas (model, repository, service, controller) para separar responsabilidades y hacer el proyecto más mantenible.

- Se implementó un flujo de estados controlado en el servicio, garantizando reglas de negocio.

Posibles mejoras
- Persistencia real en base de datos (MySQL, PostgreSQL)

- Validaciones más completas (importe positivo, divisas válidas, DNI correcto)

- Manejo de excepciones global con @ControllerAdvice

- Autenticación de usuarios y roles (cliente, gestor)

- Paginación y filtros para listar préstamos

Probando la API
Se usó Postman para probar todos los endpoints.

















