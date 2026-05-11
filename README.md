# Tienda Gamer - Arquitectura de Microservicios

Proyecto desarrollado para la Evaluacion Parcial 2 de Desarrollo FullStack 1.
La solucion modela una tienda gamer usando microservicios Spring Boot independientes, cada uno con su propia base de datos MySQL, persistencia JPA/Hibernate y migraciones Flyway.

## Integrantes

- Completar nombre integrante 1
- Completar nombre integrante 2

## Contexto del proyecto

El sistema permite administrar las operaciones principales de una tienda gamer:

- Productos disponibles para venta.
- Usuarios/clientes registrados.
- Ordenes de compra.
- Inventario por producto.
- Pagos asociados a ordenes.

Cada dominio se implementa como un microservicio independiente para mantener separacion funcional y permitir crecimiento posterior.

## Microservicios implementados

| Microservicio | Puerto | Base de datos | Recurso REST principal |
| --- | ---: | --- | --- |
| tienda-gamer-service | 8080 | db_tienda_gamer | `/productos` |
| usuario-service | 8081 | db_usuarios | `/usuarios` |
| orden-service | 8082 | db_ordenes | `/ordenes` |
| inventario-service | 8083 | db_inventario | `/inventario` |
| pago-service | 8084 | db_pagos | `/pagos` |

## Tecnologias

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- Flyway
- MySQL
- Maven Wrapper
- Lombok

## Estructura general

Cada microservicio sigue el patron CSR:

- `controller`: expone endpoints REST y arma respuestas HTTP con `ResponseEntity`.
- `service`: contiene la logica de aplicacion disponible actualmente.
- `repository`: comunica la aplicacion con la base de datos usando `JpaRepository`.
- `model`: define entidades JPA asociadas a tablas.
- `resources/db/migration`: contiene scripts Flyway para crear tablas y datos iniciales.

## Requisitos previos

- Java 21 instalado.
- MySQL o Laragon ejecutandose localmente.
- Usuario MySQL `root` sin password, o ajustar `application.properties` en cada servicio.
- Puertos 8080 a 8084 disponibles.

## Configuracion de bases de datos

Los servicios usan `createDatabaseIfNotExist=true`, por lo que las bases se crean automaticamente al iniciar si el usuario MySQL tiene permisos:

- `db_tienda_gamer`
- `db_usuarios`
- `db_ordenes`
- `db_inventario`
- `db_pagos`

Flyway ejecuta las migraciones iniciales ubicadas en:

```text
src/main/resources/db/migration
```

## Como ejecutar

Abrir una terminal por cada microservicio y ejecutar:

```bash
cd tienda-gamer-service
./mvnw spring-boot:run
```

En Windows:

```bash
cd tienda-gamer-service
mvnw.cmd spring-boot:run
```

Repetir el mismo proceso para:

```text
usuario-service
orden-service
inventario-service
pago-service
```

## Endpoints principales

### Productos

- `GET http://localhost:8080/productos`
- `POST http://localhost:8080/productos`
- `DELETE http://localhost:8080/productos/{id}`

### Usuarios

- `GET http://localhost:8081/usuarios`
- `POST http://localhost:8081/usuarios`
- `DELETE http://localhost:8081/usuarios/{id}`

### Ordenes

- `GET http://localhost:8082/ordenes`
- `POST http://localhost:8082/ordenes`
- `DELETE http://localhost:8082/ordenes/{id}`

### Inventario

- `GET http://localhost:8083/inventario`
- `POST http://localhost:8083/inventario`
- `DELETE http://localhost:8083/inventario/{id}`

### Pagos

- `GET http://localhost:8084/pagos`
- `POST http://localhost:8084/pagos`
- `DELETE http://localhost:8084/pagos/{id}`

## Ejemplos de cuerpos JSON

### Crear producto

```json
{
  "nombre": "Mouse Gamer RGB",
  "categoria": "Perifericos",
  "precio": 25000,
  "stock": 15
}
```

### Crear usuario

```json
{
  "nombre": "Niko",
  "correo": "niko@correo.cl",
  "rut": "20.123.456-7"
}
```

### Crear orden

```json
{
  "usuarioId": 1,
  "productoId": 1,
  "cantidad": 2
}
```

### Crear inventario

```json
{
  "productoId": 1,
  "stockActual": 50,
  "ubicacionBodega": "Pasillo A-12"
}
```

### Crear pago

```json
{
  "ordenId": 1,
  "monto": 150000,
  "estado": "COMPLETADO"
}
```

## Estado actual y mejoras planificadas

El proyecto contiene la base funcional de microservicios con persistencia real, migraciones y endpoints REST iniciales. Para una siguiente iteracion se consideran estas mejoras:

- Completar operaciones CRUD con busqueda por ID y actualizacion.
- Incorporar validaciones con Bean Validation y DTOs.
- Agregar manejo centralizado de excepciones con `@ControllerAdvice`.
- Agregar logs con SLF4J en operaciones principales.
- Implementar comunicacion entre microservicios con WebClient o Feign.
- Aumentar la cantidad de microservicios segun el minimo solicitado por la evaluacion.

## Pruebas sugeridas para defensa

1. Iniciar MySQL/Laragon.
2. Ejecutar al menos dos servicios.
3. Probar `GET` para confirmar datos iniciales creados por Flyway.
4. Probar `POST` para crear un nuevo registro.
5. Confirmar en MySQL que el dato se persistio.
6. Probar `DELETE` y verificar respuesta HTTP `204`.

