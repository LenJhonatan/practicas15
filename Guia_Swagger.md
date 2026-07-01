# GUÍA DE DOCUMENTACIÓN DE UNA API REST CON SWAGGER EN SPRING BOOT

---

| Curso | Soluciones Web y Aplicaciones Distribuidas |
|-------|------------------------------------------|
| Docente | Ing. Percy Crisólogo Bardales |
| Alumno | |
| Fecha | 01 de julio del 2026 |

---

## 1. Introducción

Swagger (OpenAPI) es un estándar para la documentación de APIs REST que permite describir, producir, consumir y visualizar servicios web RESTful. Spring Boot, mediante la dependencia **Springdoc OpenAPI**, permite generar automáticamente la documentación de la API y proporciona una interfaz web interactiva (Swagger UI) para probar los endpoints.

---

## 2. Dependencias agregadas

Para habilitar Swagger/OpenAPI en el proyecto Spring Boot, se agregó la siguiente dependencia en el archivo `pom.xml`:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.8.5</version>
</dependency>
```

Esta dependencia incluye:
- **springdoc-openapi**: Generación automática de la especificación OpenAPI 3.0
- **Swagger UI**: Interfaz web interactiva para visualizar y probar la API
- Integración automática con Spring Boot

---

## 3. Configuración de OpenAPI

### 3.1 Archivo de propiedades (`application.properties`)

```properties
# Swagger / OpenAPI
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
springdoc.show-actuator=true
springdoc.default-produces-media-type=application/json
```

| Propiedad | Descripción |
|-----------|-------------|
| `springdoc.api-docs.path` | Ruta donde se expone el JSON de la especificación OpenAPI |
| `springdoc.swagger-ui.path` | Ruta de la interfaz web de Swagger |
| `springdoc.swagger-ui.operationsSorter` | Ordenar operaciones por método HTTP (GET, POST, PUT, DELETE) |
| `springdoc.show-actuator` | Mostrar endpoints de Actuator en Swagger |
| `springdoc.default-produces-media-type` | Tipo de contenido por defecto |

### 3.2 Configuración personalizada (`OpenApiConfig.java`)

```java
package config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080/api/v1");
        localServer.setDescription("Servidor local de desarrollo");

        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion de Estudiantes")
                        .version("1.0.0")
                        .description("API REST para la gestion de estudiantes " +
                                      "con operaciones CRUD y paginacion. " +
                                      "Incluye validacion de datos con Jakarta Validation " +
                                      "y documentacion Swagger/OpenAPI.")
                        .contact(new Contact()
                                .name("Soporte Tecnico")
                                .email("soporte@upn.pe")
                                .url("https://www.upn.pe"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(localServer));
    }
}
```

**Elementos configurados:**

| Elemento | Valor | Descripción |
|----------|-------|-------------|
| **Title** | API de Gestión de Estudiantes | Nombre de la API |
| **Version** | 1.0.0 | Versión actual |
| **Description** | API REST para la gestión de estudiantes... | Descripción detallada |
| **Contact** | Soporte Técnico - soporte@upn.pe | Información de contacto |
| **License** | Apache 2.0 | Licencia de uso |
| **Server** | http://localhost:8080/api/v1 | URL base del servidor |

---

## 4. Anotaciones Swagger en el Controlador

### 4.1 Controlador (`EstudianteController.java`)

```java
@RestController
@RequestMapping("/api/estudiantes")
@Tag(name = "Estudiantes", description = "CRUD de estudiantes con paginacion de 7 en 7")
public class EstudianteController {

    private static final int TAMANO_PAGINA = 7;
    private final EstudianteService estudianteService;

    @GetMapping
    @Operation(summary = "Listar estudiantes paginados (7 por pagina)")
    public ResponseEntity<Page<EstudianteDTO>> listar(
            @RequestParam(defaultValue = "0") int page) { ... }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un estudiante por su id")
    public ResponseEntity<EstudianteDTO> obtenerPorId(@PathVariable Long id) { ... }

    @PostMapping
    @Operation(summary = "Crear un nuevo estudiante")
    public ResponseEntity<EstudianteDTO> crear(
            @Valid @RequestBody EstudianteDTO estudianteDTO,
            UriComponentsBuilder uriBuilder) { ... }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un estudiante existente")
    public ResponseEntity<EstudianteDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody EstudianteDTO estudianteDTO) { ... }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un estudiante por su id")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) { ... }

    @PostMapping("/seed")
    @Operation(summary = "Insertar los 20 registros demo (seeder)")
    public ResponseEntity<String> seed() { ... }
}
```

**Anotaciones Swagger utilizadas:**

| Anotación | Ubicación | Propósito |
|-----------|-----------|-----------|
| `@Tag` | Clase | Agrupa los endpoints bajo la etiqueta "Estudiantes" |
| `@Operation` | Método | Describe cada operación con un resumen |
| `@Schema` | DTO/Model | Describe los campos de los modelos de datos |

### 4.2 Anotaciones en el DTO (`EstudianteDTO.java`)

```java
@Schema(description = "DTO para crear o actualizar un estudiante")
public class EstudianteDTO {

    @Schema(description = "ID del estudiante (autogenerado)", 
            example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Documento nacional de identidad", example = "12345678")
    @NotBlank(message = "El DNI no puede estar vacio")
    @Size(min = 8, max = 8, message = "El DNI debe tener 8 caracteres")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 digitos numericos")
    private String dni;

    @Schema(description = "Apellido paterno del estudiante", example = "Garcia")
    @NotBlank(message = "El apellido paterno no puede estar vacio")
    @Size(min = 2, max = 50, message = "El apellido paterno debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "El apellido paterno solo debe contener letras")
    private String apepaterno;
    
    // ... campos similares para apematerno, nombres, correo
}
```

### 4.3 Anotaciones en la Entidad (`Estudiante.java`)

```java
@Entity
@Table(name = "estudiantes")
@Schema(description = "Entidad que representa a un estudiante en la base de datos")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico del estudiante (autogenerado)", 
            example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Documento nacional de identidad", example = "12345678")
    private String dni;

    @Schema(description = "Apellido paterno del estudiante", example = "Garcia")
    private String apepaterno;

    @Schema(description = "Apellido materno del estudiante", example = "Lopez")
    private String apematerno;

    @Schema(description = "Nombres del estudiante", example = "Juan Carlos")
    private String nombres;

    @Schema(description = "Correo electronico del estudiante", 
            example = "juan.garcia@example.com")
    private String correo;
}
```

---

## 5. Endpoints Documentados

La API expone los siguientes endpoints, todos documentados automáticamente por Swagger:

| Método | Ruta | Descripción | Códigos HTTP |
|--------|------|-------------|--------------|
| **GET** | `/api/estudiantes?page=0` | Listar estudiantes paginados (7 por página) | 200 OK |
| **GET** | `/api/estudiantes/{id}` | Obtener un estudiante por su ID | 200 OK, 404 Not Found |
| **POST** | `/api/estudiantes` | Crear un nuevo estudiante | 201 Created, 400 Bad Request, 409 Conflict |
| **PUT** | `/api/estudiantes/{id}` | Actualizar un estudiante existente | 200 OK, 400 Bad Request, 404 Not Found, 409 Conflict |
| **DELETE** | `/api/estudiantes/{id}` | Eliminar un estudiante por su ID | 204 No Content, 404 Not Found |
| **POST** | `/api/estudiantes/seed` | Insertar 20 registros demo (seeder) | 201 Created |

### Validaciones documentadas:

| Campo | Validación | Mensaje de error |
|-------|-----------|------------------|
| `dni` | @NotBlank, @Size(8), @Pattern(\\d{8}) | "El DNI debe tener 8 digitos numericos" |
| `apepaterno` | @NotBlank, @Size(2-50), @Pattern(letras) | "El apellido paterno no puede estar vacio" |
| `apematerno` | @NotBlank, @Size(2-50), @Pattern(letras) | "El apellido materno no puede estar vacio" |
| `nombres` | @NotBlank, @Size(2-100), @Pattern(letras) | "Los nombres no pueden estar vacios" |
| `correo` | @NotBlank, @Size(max=150), @Pattern(email) | "El correo debe tener un formato valido" |

### Reglas de negocio documentadas:

- **DNI duplicado**: Si se intenta crear un estudiante con un DNI ya existente, la API responde con **HTTP 409 Conflict** y el mensaje: "Ya existe un estudiante con el dni X".
- **Recurso no encontrado**: Si se solicita un ID que no existe, la API responde con **HTTP 404 Not Found** y el mensaje: "No existe un estudiante con id X".

---

## 6. Acceso a Swagger UI

### 6.1 Local (desarrollo)

Una vez ejecutada la aplicación localmente, Swagger UI está disponible en:

```
http://localhost:8080/api/v1/swagger-ui.html
```

La especificación OpenAPI en formato JSON está disponible en:

```
http://localhost:8080/api/v1/api-docs
```

### 6.2 Despliegue (Railway)

Una vez desplegada, Swagger UI está disponible en:

```
https://spsw-api.up.railway.app/api/v1/swagger-ui.html
```

### 6.3 Uso de Swagger UI

La interfaz de Swagger UI permite:

1. **Visualizar todos los endpoints** agrupados por la etiqueta "Estudiantes"
2. **Probar cada endpoint** directamente desde el navegador:
   - Hacer clic en un endpoint para expandirlo
   - Hacer clic en **"Try it out"**
   - Ingresar los parámetros requeridos
   - Hacer clic en **"Execute"**
3. **Ver los códigos de respuesta** y los modelos de datos
4. **Descargar la especificación OpenAPI** en formato JSON

### 6.4 Ejemplo de uso desde Swagger UI

**Probar GET /api/estudiantes:**
1. Expandir el endpoint GET
2. Click en "Try it out"
3. Ingresar `page = 0`
4. Click en "Execute"
5. Observar la respuesta JSON con los 7 primeros estudiantes

**Probar POST /api/estudiantes:**
1. Expandir el endpoint POST
2. Click en "Try it out"
3. Editar el JSON del body:
   ```json
   {
     "dni": "87654321",
     "apepaterno": "Perez",
     "apematerno": "Paredes",
     "nombres": "Maria",
     "correo": "maria.perez@upn.pe"
   }
   ```
4. Click en "Execute"
5. Observar la respuesta 201 Created con el ID asignado

---

## 7. Estructura de Respuestas

### 7.1 Respuesta exitosa (GET /api/estudiantes?page=0)

```json
{
  "content": [
    {
      "id": 1,
      "dni": "00331277",
      "apepaterno": "Escalante",
      "apematerno": "Toribio",
      "nombres": "Sandro Selim",
      "correo": "sandro.escalante@upn.pe"
    },
    {
      "id": 2,
      "dni": "00353863",
      "apepaterno": "Sanchez",
      "apematerno": "Lozano",
      "nombres": "Mirko Emerson",
      "correo": "mirko.sanchez@upn.pe"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 7
  },
  "totalElements": 20,
  "totalPages": 3,
  "first": true,
  "last": false
}
```

### 7.2 Respuesta de error (404 Not Found)

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "No existe un estudiante con id 99"
}
```

### 7.3 Respuesta de error (409 Conflict)

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Ya existe un estudiante con el dni 00331277"
}
```

### 7.4 Respuesta de error (400 Bad Request - validación)

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "errors": [
    "El DNI debe tener 8 digitos numericos",
    "El correo debe tener un formato valido"
  ]
}
```

---

## 8. Capturas de Pantalla

> **Nota:** Incluir aquí las siguientes capturas de pantalla:
> 1. Swagger UI mostrando todos los endpoints del controlador
> 2. Ejecución exitosa de GET /api/estudiantes desde Swagger UI
> 3. Ejecución exitosa de POST /api/estudiantes/seed desde Swagger UI
> 4. Esquema del modelo EstudianteDTO en Swagger
> 5. Respuesta de error 404 mostrada en Swagger UI

---

## 9. Código Fuente

### 9.1 OpenApiConfig.java
```java
package config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080/api/v1");
        localServer.setDescription("Servidor local de desarrollo");

        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion de Estudiantes")
                        .version("1.0.0")
                        .description("API REST para la gestion de estudiantes " +
                                      "con operaciones CRUD y paginacion.")
                        .contact(new Contact()
                                .name("Soporte Tecnico")
                                .email("soporte@upn.pe")
                                .url("https://www.upn.pe"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(localServer));
    }
}
```

### 9.2 application.properties (sección Swagger)
```properties
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
springdoc.show-actuator=true
springdoc.default-produces-media-type=application/json
```

### 9.3 pom.xml (dependencia Swagger)
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.8.5</version>
</dependency>
```

---

## 10. Conclusión

La implementación de Swagger/OpenAPI en el proyecto Spring Boot permitió:

1. **Documentar automáticamente** todos los endpoints REST de la API.
2. **Proporcionar una interfaz interactiva** (Swagger UI) para probar los endpoints sin necesidad de herramientas externas.
3. **Estandarizar la documentación** siguiendo la especificación OpenAPI 3.0.
4. **Mejorar la experiencia del desarrollador** al consumir la API, ya que pueden explorar los endpoints y entender los parámetros requeridos.
5. **Facilitar la integración** con otros sistemas al proporcionar la especificación en formato JSON.

Swagger se ha convertido en un estándar de facto para la documentación de APIs REST, y su integración con Spring Boot mediante Springdoc OpenAPI es sencilla y altamente recomendada para cualquier proyecto.

---

*Documento generado el 01 de julio del 2026*
