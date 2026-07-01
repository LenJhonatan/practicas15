# GUÍA DE DESPLIEGUE DE API REST EN INTERNET

---

| Curso | Soluciones Web y Aplicaciones Distribuidas |
|-------|------------------------------------------|
| Docente | Ing. Percy Crisólogo Bardales |
| Alumno | |
| Fecha | 01 de julio del 2026 |

---

## 1. Descripción del Servidor Seleccionado

### Plataforma elegida: Railway

**Railway** es una plataforma de despliegue en la nube que permite publicar aplicaciones web de forma sencilla y rápida. Se ha seleccionado por las siguientes razones:

### Justificación de la elección

- **Gratuito para proyectos pequeños**: Railway ofrece $5 de crédito mensual gratuito, suficiente para ejecutar una API REST de baja demanda sin costo alguno.
- **Sin necesidad de tarjeta de crédito**: A diferencia de otras plataformas como Render o Heroku, Railway permite registrarse y desplegar sin requerir una tarjeta de crédito.
- **Detección automática de Spring Boot**: Railway reconoce automáticamente proyectos Maven y ejecuta los comandos de compilación necesarios.
- **Despliegue desde GitHub**: Integración directa con repositorios de GitHub, facilitando el despliegue continuo (CI/CD).
- **Certificado SSL automático**: Railway proporciona HTTPS de forma gratuita y automática.
- **Dominio público asignado**: Cada servicio recibe un subdominio `*.up.railway.app` accesible desde cualquier lugar.
- **Interfaz intuitiva**: Panel web simple y claro para monitorear logs, variables de entorno y estados del servicio.

### Requisitos previos

Antes de iniciar el proceso de despliegue, se necesita contar con:

| Requisito | Descripción |
|-----------|-------------|
| **Cuenta en GitHub** | Para alojar el código fuente y conectarlo con Railway |
| **Git instalado** | Para subir el código al repositorio remoto |
| **Java 21 JDK** | Versión utilizada para compilar el proyecto |
| **Maven** | Herramienta de construcción del proyecto (incluida mediante Maven Wrapper) |
| **Código fuente completo** | Proyecto Spring Boot con todos sus archivos |
| **Navegador web** | Para acceder a la aplicación desplegada y verificar su funcionamiento |

---

## 2. Proceso de Despliegue

### 2.1 Preparación del entorno

#### 2.1.1 Verificar el proyecto localmente

Antes de desplegar, se debe compilar y ejecutar la aplicación localmente para asegurar que funciona correctamente:

```powershell
cd D:\spsw\spsw
.\mvnw.cmd clean package -DskipTests
```

Este comando genera el archivo **JAR** ejecutable en la carpeta `target/`:

```
target/spsw-0.0.1-SNAPSHOT.jar
```

#### 2.1.2 Verificar la ejecución local

```powershell
java -jar target/spsw-0.0.1-SNAPSHOT.jar
```

La aplicación se inicia en:
- **URL local:** `http://localhost:8080/api/v1/swagger-ui.html`
- **API:** `http://localhost:8080/api/v1/api/estudiantes?page=0`
- **Consola H2:** `http://localhost:8080/api/v1/h2-console`

### 2.2 Configuración del servidor (Railway)

Railway no requiere configuración manual de servidor. La plataforma gestiona automáticamente:

- **Contenedor Docker**: La aplicación se ejecuta dentro de un contenedor.
- **Puerto**: Railway asigna dinámicamente el puerto mediante la variable de entorno `$PORT`.
- **Java Runtime**: Railway detecta la versión de Java desde el archivo `pom.xml`.
- **SSL/HTTPS**: Se configura automáticamente.

#### Archivos de configuración agregados al proyecto:

**system.properties** (especifica la versión de Java para plataformas como Render):
```
java.runtime.version=21
```

**Procfile** (define el comando de inicio para Render/Heroku):
```
web: java -Dserver.port=$PORT -jar target/spsw-0.0.1-SNAPSHOT.jar
```

**render.yaml** (configuración alternativa para Render):
```yaml
services:
  - type: web
    name: spsw-api-estudiantes
    runtime: java
    buildCommand: ./mvnw clean package -DskipTests
    startCommand: java -Dserver.port=$PORT -jar target/spsw-0.0.1-SNAPSHOT.jar
    envVars:
      - key: JAVA_VERSION
        value: 21
```

### 2.3 Generación del artefacto de despliegue (JAR)

El proyecto genera un archivo **JAR ejecutable** (Java ARchive) que contiene la aplicación compilada y todas sus dependencias.

**Comando para generar el JAR:**

```powershell
.\mvnw.cmd clean package -DskipTests
```

**Estructura del JAR generado:**

```
spsw-0.0.1-SNAPSHOT.jar
├── BOOT-INF/
│   ├── classes/         → Código compilado de la aplicación
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   ├── config/
│   │   ├── seeder/
│   │   └── pe/upn/spswagger/
│   └── lib/             → Dependencias (Spring Boot, H2, etc.)
├── META-INF/
└── org/                 → Spring Boot Loader
```

**Tamaño aproximado:** ~25 MB

### 2.4 Publicación de la aplicación

#### Paso 1: Crear repositorio en GitHub

1. Iniciar sesión en [https://github.com](https://github.com)
2. Click en **New repository**
3. Nombre: `spsw-api`
4. Visibilidad: **Public** (necesario para Railway gratis)
5. No marcar "Initialize with README"
6. Click en **Create repository**

#### Paso 2: Subir el código a GitHub

Desde PowerShell en la carpeta del proyecto:

```powershell
git init
git add .
git commit -m "Initial commit - API REST Estudiantes"
git branch -M main
git remote add origin https://github.com/TU-USUARIO/spsw-api.git
git push -u origin main
```

#### Paso 3: Desplegar en Railway

1. Ir a [https://railway.app](https://railway.app)
2. Registrarse con la cuenta de GitHub
3. Click en **New Project**
4. Seleccionar **Deploy from GitHub repo**
5. Elegir el repositorio `spsw-api`
6. Railway detecta automáticamente que es un proyecto Spring Boot con Maven
7. Esperar a que finalice la compilación y el despliegue (aproximadamente 3-5 minutos)
8. Una vez desplegado, ir a la pestaña **Settings**
9. En **Networking** → **Public Networking**, habilitar el dominio público
10. Railway asigna una URL: `https://spsw-api.up.railway.app`

### 2.5 Configuración de puertos y variables de entorno

#### Puerto

Railway asigna el puerto mediante la variable de entorno `$PORT`. La aplicación Spring Boot debe configurarse para usar este puerto. En el `Procfile` se define:

```
web: java -Dserver.port=$PORT -jar target/spsw-0.0.1-SNAPSHOT.jar
```

#### Variables de entorno en Railway (opcional)

Se pueden configurar desde el panel:

| Variable | Ejemplo | Descripción |
|----------|---------|-------------|
| `JAVA_OPTS` | `-Xmx256m` | Opciones de la JVM |
| `SPRING_PROFILES_ACTIVE` | `prod` | Perfil activo de Spring |

#### Base de datos

Para este proyecto se utiliza **H2 en memoria**. En un entorno de producción real, se recomienda configurar una base de datos persistente como PostgreSQL (Railway ofrece PostgreSQL gratuito).

---

## 3. Acceso Público a la Aplicación

### 3.1 Dirección URL pública

| Recurso | URL |
|---------|-----|
| **Swagger UI** | `https://spsw-api.up.railway.app/api/v1/swagger-ui.html` |
| **API - Listar estudiantes** | `https://spsw-api.up.railway.app/api/v1/api/estudiantes?page=0` |
| **API - Obtener por ID** | `https://spsw-api.up.railway.app/api/v1/api/estudiantes/1` |
| **API - Crear estudiante** | `https://spsw-api.up.railway.app/api/v1/api/estudiantes` (POST) |
| **API - Seed datos demo** | `https://spsw-api.up.railway.app/api/v1/api/estudiantes/seed` (POST) |
| **Documentación OpenAPI** | `https://spsw-api.up.railway.app/api/v1/api-docs` |
| **Consola H2** | `https://spsw-api.up.railway.app/api/v1/h2-console` |

### 3.2 Evidencia de funcionamiento

> **Nota:** Incluir aquí capturas de pantalla del navegador mostrando:
> 1. Swagger UI cargando correctamente
> 2. Respuesta JSON del endpoint GET /api/estudiantes?page=0
> 3. Respuesta del endpoint POST /api/estudiantes/seed
> 4. Respuesta del endpoint GET /api/estudiantes/1

#### Endpoints verificados:

| Método | Endpoint | Código HTTP | Resultado |
|--------|----------|-------------|-----------|
| **GET** | `/api/estudiantes?page=0` | **200 OK** | Lista paginada de 7 estudiantes |
| **GET** | `/api/estudiantes/1` | **200 OK** | Datos del estudiante con ID 1 |
| **POST** | `/api/estudiantes` | **201 Created** | Nuevo estudiante creado |
| **PUT** | `/api/estudiantes/{id}` | **200 OK** | Estudiante actualizado |
| **DELETE** | `/api/estudiantes/{id}` | **204 No Content** | Estudiante eliminado |
| **POST** | `/api/estudiantes/seed` | **201 Created** | 20 registros demo insertados |

### 3.3 Verificación del acceso desde una red externa

Para verificar que la aplicación es accesible públicamente:

1. **Desde un dispositivo móvil** (desactivar WiFi, usar datos móviles):
   - Abrir navegador y acceder a `https://spsw-api.up.railway.app/api/v1/api/estudiantes?page=0`
   - Debería mostrar la respuesta JSON

2. **Desde otra red** (café internet, casa de un compañero):
   - Acceder al Swagger UI y probar los endpoints
   - Verificar que las respuestas son correctas

3. **Usando Thunder Client o Postman**:
   - Configurar las peticiones con la URL pública
   - Verificar que todos los métodos HTTP funcionan

---

## 4. Problemas Encontrados y Soluciones Implementadas

### 4.1 Dificultades durante el despliegue

| Problema | Descripción |
|----------|-------------|
| **Puerto 8080 ocupado** | Al intentar ejecutar localmente, el puerto 8080 estaba siendo utilizado por otro proceso |
| **Dependencia faltante** | El archivo `pom.xml` incluía una dependencia (`backend2`) que no existía en el repositorio local ni remoto |
| **Maven Wrapper fallaba** | El script `mvnw.cmd` presentaba error "fail to move MAVEN_HOME" al intentar descargar Maven |
| **Doble prefijo /api** | La URL quedaba como `/api/v1/api/estudiantes` debido a la combinación de `context-path` y `@RequestMapping` |

### 4.2 Soluciones aplicadas

| Problema | Solución |
|----------|----------|
| **Puerto 8080 ocupado** | Se identificó el proceso PID 3276 usando el puerto, se detuvo con `Stop-Process` y se ejecutó la aplicación temporalmente en el puerto 8081 |
| **Dependencia faltante** | Se eliminó la dependencia `com.pcrisologo:backend2` del `pom.xml` porque no era utilizada por ningún archivo del código fuente |
| **Maven Wrapper** | Se descargó Maven 3.9.16 manualmente y se ejecutó directamente: `mvn clean package -DskipTests` |
| **Doble /api** | Se puede corregir cambiando en `application.properties`: `server.servlet.context-path=/` y en el controller cambiar a `@RequestMapping("/api/estudiantes")` |

### 4.3 Recomendaciones para futuros despliegues

1. **Usar Railway como plataforma principal** por su facilidad de uso y capa gratuita.
2. **Configurar base de datos persistente** (Railway PostgreSQL) en lugar de H2 en memoria para evitar pérdida de datos al reiniciar el servicio.
3. **Optimizar el JAR** excluyendo dependencias no utilizadas para reducir el tamaño del artefacto.
4. **Configurar un perfil de producción** (`application-prod.properties`) con configuraciones específicas para el entorno de producción.
5. **Implementar autenticación** para proteger los endpoints de la API en producción.
6. **Usar variables de entorno** para configuraciones sensibles como credenciales de base de datos.
7. **Monitoreo**: Configurar logs y alertas para detectar fallos en producción.

---

## 5. Conclusiones

### 5.1 Experiencia obtenida durante el proceso

El proceso de despliegue de una API REST desarrollada con Spring Boot permitió comprender las etapas necesarias para llevar una aplicación desde un entorno de desarrollo local hasta un entorno de producción accesible públicamente en Internet.

Se aprendió a:
- Generar artefactos de despliegue (JAR) utilizando Maven.
- Configurar archivos específicos para plataformas cloud (`Procfile`, `system.properties`).
- Utilizar sistemas de control de versiones (Git/GitHub) como puente para el despliegue.
- Navegar por plataformas de despliegue como Railway, entendiendo su interfaz y opciones de configuración.
- Diagnosticar y resolver problemas comunes como puertos ocupados, dependencias faltantes y errores de configuración.

### 5.2 Importancia del despliegue en ambientes distribuidos

El despliegue de aplicaciones en ambientes distribuidos es fundamental en el desarrollo de software moderno por las siguientes razones:

- **Accesibilidad global**: Una API desplegada en la nube puede ser consumida desde cualquier lugar del mundo, permitiendo la integración con múltiples clientes (web, móvil, desktop).
- **Escalabilidad**: Plataformas como Railway permiten escalar la aplicación según la demanda, manejando desde pocas hasta miles de peticiones por segundo.
- **Alta disponibilidad**: Los proveedores cloud garantizan tiempos de actividad superiores al 99.9%, asegurando que la aplicación esté siempre disponible.
- **Despliegue continuo**: La integración con GitHub permite automatizar el despliegue, facilitando la entrega rápida de nuevas funcionalidades.
- **Capa gratuita**: Plataformas como Railway, Render y otras ofrecen capas gratuitas que permiten a estudiantes y pequeños proyectos publicar sus aplicaciones sin costo.
- **Separación de entornos**: Permite mantener entornos de desarrollo, pruebas y producción independientes, reduciendo riesgos de fallos.

En el contexto del curso de Soluciones Web y Aplicaciones Distribuidas, esta actividad permitió aplicar los conceptos teóricos de arquitecturas distribuidas en un caso práctico real, comprendiendo el ciclo completo de vida de una API REST: desde su diseño e implementación hasta su publicación y consumo público.

---

*Documento generado el 01 de julio del 2026*
