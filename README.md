# Sistema de Calculo IAC - Evidencia 2

## Descripcion General
Aplicacion web RESTful desarrollada con Spring Boot para la gestion y calculo del Indice de Adiposidad Corporal (IAC). Implementa arquitectura MVC, servicios REST completos (CRUD), filtros de validacion y persistencia con base de datos H2.

## Tecnologias Utilizadas
- **Java 17+**
- **Spring Boot 3.2.2**
  - Spring Web (REST API)
  - Spring Data JPA (Persistencia)
- **H2 Database** (Base de datos en memoria)
- **Maven** (Gestion de dependencias)
- **Lombok** (Reduccion de codigo boilerplate)

## Estructura del Proyecto

```
IACSpringApp/
├── src/
│   └── main/
│       ├── java/com/evidencia2/iac/
│       │   ├── IACSpringApp.java           # Clase principal
│       │   ├── controller/
│       │   │   └── IACController.java      # Controlador REST
│       │   ├── service/
│       │   │   └── IACService.java         # Logica de negocio
│       │   ├── repository/
│       │   │   └── IACRepository.java      # Acceso a datos
│       │   ├── model/
│       │   │   └── RegistroIAC.java        # Entidad JPA
│       │   └── filter/
│       │       ├── ValidacionIACFilter.java # Filtro de validacion
│       │       └── CachedBodyHttpServletRequest.java
│       └── resources/
│           └── application.properties       # Configuracion
├── pom.xml                                  # Dependencias Maven
├── test-api.html                            # Interfaz de prueba
└── Documentacion_Tecnica.md                 # Documentacion completa
```

## Arquitectura

### Patron MVC (Model-View-Controller)
- **Model**: `RegistroIAC` - Entidad JPA con logica de calculo IAC
- **Controller**: `IACController` - Endpoints REST
- **Service**: `IACService` - Capa de logica de negocio
- **Repository**: `IACRepository` - Acceso a base de datos

### Filtros
- **ValidacionIACFilter**: Intercepta peticiones POST para validar:
  - Content-Type (application/json)
  - Rangos de datos (estatura: 0.5-2.5m, cadera: 40-200cm)
  - Formato JSON valido

## Endpoints REST (CRUD Completo)

| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | `/api/iac` | Listar todos los registros |
| POST | `/api/iac` | Crear nuevo registro (calcula IAC automaticamente) |
| GET | `/api/iac/{id}` | Obtener registro por ID |
| PUT | `/api/iac/{id}` | Actualizar registro existente |
| DELETE | `/api/iac/{id}` | Eliminar registro |

### Ejemplo de Peticiones

**Crear registro (POST):**
```bash
curl -X POST http://localhost:8081/api/iac \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan Perez",
    "edad": 30,
    "sexo": "M",
    "estatura": 1.75,
    "cadera": 100
  }'
```

**Listar registros (GET):**
```bash
curl http://localhost:8081/api/iac
```

**Actualizar registro (PUT):**
```bash
curl -X PUT http://localhost:8081/api/iac/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan Actualizado",
    "edad": 31,
    "sexo": "M",
    "estatura": 1.76,
    "cadera": 102
  }'
```

**Eliminar registro (DELETE):**
```bash
curl -X DELETE http://localhost:8081/api/iac/1
```

## Formula IAC
```
IAC = (Cadera (cm) / Estatura (m)^1.5) - 18
```

El calculo se realiza automaticamente en la entidad `RegistroIAC` antes de persistir los datos.

## Instalacion y Ejecucion

### Requisitos Previos
- JDK 17 o superior
- Maven 3.6+
- NetBeans 8.2+ (opcional)

### Opcion 1: Maven (Linea de Comandos)
```bash
cd IACSpringApp
mvn spring-boot:run
```

### Opcion 2: NetBeans
1. Abrir NetBeans
2. File → Open Project
3. Seleccionar el directorio `IACSpringApp`
4. Click derecho en el proyecto → Run (F6)

### Opcion 3: JAR Ejecutable
```bash
mvn clean package
java -jar target/IACSpringApp-1.0-SNAPSHOT.jar
```

## Acceso a la Aplicacion

- **API REST**: http://localhost:8081/api/iac
- **Consola H2**: http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:iacdb`
  - Usuario: `sa`
  - Password: `password`
- **Interfaz de Prueba**: Abrir `test-api.html` en un navegador

## Configuracion

El archivo `application.properties` contiene:
```properties
server.port=8081
spring.datasource.url=jdbc:h2:mem:iacdb
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=update
```

## Dependencias Maven

```xml
<dependencies>
    <!-- Spring Boot Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Spring Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- H2 Database -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    
    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

## Funcionalidades Implementadas

- [x] Spring Framework (Spring Boot 3.2.2)
- [x] Arquitectura MVC en capas
- [x] Filtro de validacion de datos
- [x] Servicio RESTful con CRUD completo
- [x] Controladores REST con metodos HTTP correctos
- [x] Persistencia con JPA/Hibernate
- [x] Base de datos H2 en memoria
- [x] Calculo automatico de IAC
- [x] Validacion de rangos de datos
- [x] Logging y auditoria
- [x] Documentacion tecnica completa

## Autor
Milton Menchaca

## Licencia
Proyecto academico - Evidencia 2
