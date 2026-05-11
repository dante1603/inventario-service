# Guia Rapida de Defensa Tecnica

Esta guia resume que explicar, que mostrar y que practicar antes de la defensa individual.

## Mensaje principal

El proyecto representa una tienda gamer dividida en microservicios independientes. Cada microservicio controla un dominio especifico, tiene su propia base de datos y expone endpoints REST para operar sobre sus datos.

## Arquitectura actual

- `tienda-gamer-service`: administra productos.
- `usuario-service`: administra usuarios.
- `orden-service`: administra ordenes.
- `inventario-service`: administra stock por producto.
- `pago-service`: administra pagos asociados a ordenes.

## Como explicar CSR

Controller:
Recibe solicitudes HTTP, llama al servicio correspondiente y responde usando `ResponseEntity`.

Service:
Contiene la logica de aplicacion. Actualmente concentra operaciones de listar, guardar y eliminar.

Repository:
Extiende `JpaRepository`, lo que entrega operaciones CRUD reales contra MySQL sin escribir SQL manual para cada operacion.

Model:
Define las entidades JPA y su mapeo a tablas creadas por Flyway.

## Como explicar persistencia

Cada servicio tiene:

- Una entidad con `@Entity`.
- Un repositorio con `JpaRepository`.
- Un archivo `application.properties` con conexion a MySQL.
- Una migracion Flyway `V1__...sql` que crea la tabla y carga datos iniciales.

Ejemplo para productos:

- Entidad: `Producto`
- Tabla: `productos`
- Base: `db_tienda_gamer`
- Endpoint: `/productos`

## Prueba REST minima

Productos:

```http
GET http://localhost:8080/productos
```

Crear producto:

```json
{
  "nombre": "Audifonos Gamer",
  "categoria": "Audio",
  "precio": 39990,
  "stock": 8
}
```

Usuarios:

```http
GET http://localhost:8081/usuarios
```

Crear usuario:

```json
{
  "nombre": "Cliente Demo",
  "correo": "cliente.demo@correo.cl",
  "rut": "11.111.111-1"
}
```

## Cambios en vivo que conviene practicar

### 1. Agregar busqueda por ID

En el service:

```java
public Optional<Producto> buscarPorId(Long id) {
    return productoRepository.findById(id);
}
```

En el controller:

```java
@GetMapping("/{id}")
public ResponseEntity<Producto> getById(@PathVariable Long id) {
    return productoService.buscarPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}
```

Que explicar:
Se usa `Optional` para controlar el caso en que el producto no exista y responder `404 Not Found`.

### 2. Agregar validacion simple

En el `pom.xml`, agregar dependencia de validation si no existe:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

En la entidad o DTO:

```java
@NotBlank
private String nombre;

@NotNull
@Positive
private Double precio;
```

En el controller:

```java
public ResponseEntity<Producto> create(@Valid @RequestBody Producto producto)
```

Que explicar:
La API evita guardar datos incompletos o invalidos antes de llegar a la base de datos.

### 3. Agregar log simple

```java
private static final Logger logger = LoggerFactory.getLogger(ProductoService.class);
```

```java
logger.info("Creando producto con nombre: {}", producto.getNombre());
```

Que explicar:
Los logs permiten seguir eventos importantes cuando se ejecuta el servicio.

## Preguntas probables y respuesta corta

Por que microservicios:
Porque cada dominio puede evolucionar, desplegarse y persistir datos de forma independiente.

Por que Flyway:
Porque permite versionar la estructura de la base de datos y recrearla de forma controlada.

Por que JPA:
Porque permite mapear clases Java a tablas relacionales y usar repositorios para CRUD real.

Por que ResponseEntity:
Porque permite controlar cuerpo, estado HTTP y respuesta final del endpoint.

Que falta mejorar:
Completar CRUD, validaciones, excepciones, logs, comunicacion entre servicios y aumentar cantidad de microservicios si el docente exige estrictamente el minimo de 10.

## Orden recomendado para defender

1. Explicar dominio general.
2. Mostrar carpetas de microservicios.
3. Abrir un servicio y explicar CSR.
4. Mostrar entidad, repositorio, servicio y controller.
5. Mostrar `application.properties`.
6. Mostrar migracion Flyway.
7. Ejecutar o explicar prueba REST.
8. Hacer un cambio pequeno en vivo, idealmente `GET /{id}`.

