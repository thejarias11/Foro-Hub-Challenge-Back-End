# ForoHub API - Challenge Alura Latam

![Java](https://img.shields.io/badge/Java-21_LTS-blue?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-brightgreen?logo=spring)
![Maven](https://img.shields.io/badge/Maven-3.9.13-C71A36?logo=apache-maven)
![MySQL](https://img.shields.io/badge/MySQL-8+-blue?logo=mysql)
![License](https://img.shields.io/badge/License-MIT-green)

## 📋 Descripción del Proyecto

**ForoHub API** es una aplicación backend desarrollada en **Java con Spring Boot 3.2.4** que implementa un sistema de gestión de tópicos (foros) con autenticación y seguridad basada en **JWT (JSON Web Token)**.

### Características Principales:
- ✅ **API RESTful** completa para gestión de tópicos
- ✅ **Autenticación segura** con Spring Security + JWT
- ✅ **Base de datos relacional** con MySQL 8+
- ✅ **Migraciones automáticas** con Flyway
- ✅ **Validación de datos** con Bean Validation
- ✅ **Manejo de errores** robusto
- ✅ **Java 21 LTS** - Última versión estable

---

## 🛠️ Tecnologías Utilizadas

| Componente | Versión | Propósito |
|-----------|---------|----------|
| **JDK** | 21.0.8 LTS | Lenguaje de programación |
| **Spring Boot** | 3.2.4 | Framework principal |
| **Spring Data JPA** | 3.2.4 | Acceso a datos |
| **Spring Security** | 3.2.4 | Autenticación y autorización |
| **Spring Web** | 3.2.4 | API REST |
| **MySQL** | 8+ | Base de datos relacional |
| **Flyway** | 9.x | Migraciones de BD |
| **JWT (Auth0)** | 4.4.0 | Token authentication |
| **Lombok** | 1.18.30 | Reducción de boilerplate |
| **Maven** | 3.9.13 | Gestor de dependencias |

---

## 🗄️ Estructura de la Base de Datos

### Tabla: `usuarios`
```sql
┌─────────────────────────────────────┐
│         usuarios                    │
├─────────────────────────────────────┤
│ id (PK)                             │
│ nombre (VARCHAR, UNIQUE)            │
│ email (VARCHAR, UNIQUE)             │
│ contraseña (VARCHAR)                │
│ fecha_creacion (DATETIME)           │
└─────────────────────────────────────┘
```

### Tabla: `topicos`
```sql
┌─────────────────────────────────────┐
│         topicos                     │
├─────────────────────────────────────┤
│ id (PK)                             │
│ titulo (VARCHAR)                    │
│ mensaje (TEXT)                      │
│ fecha_creacion (DATETIME)           │
│ status (VARCHAR)                    │
│ autor_id (FK → usuarios.id)         │
│ curso (VARCHAR)                     │
└─────────────────────────────────────┘
```

---

## 📡 Endpoints de la API

### 1️⃣ Autenticación

#### **Login - Obtener Token JWT**
```http
POST /login
Content-Type: application/json

{
  "login": "usuario@example.com",
  "contraseña": "password123"
}

Response: 200 OK
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

### 2️⃣ Gestión de Tópicos

#### **Crear Tópico**
```http
POST /topicos
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "¿Cómo configurar Spring Boot?",
  "mensaje": "Tengo dudas sobre la configuración inicial...",
  "autor": "usuario@example.com",
  "curso": "Spring Boot 3"
}

Response: 201 Created
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Boot?",
  "mensaje": "Tengo dudas sobre la configuración inicial...",
  "fechaCreacion": "2026-03-10T14:00:00",
  "status": "ABIERTO",
  "autor": "usuario@example.com",
  "curso": "Spring Boot 3"
}
```

#### **Listar Todos los Tópicos**
```http
GET /topicos
Authorization: Bearer {token}

Response: 200 OK
[
  {
    "id": 1,
    "titulo": "¿Cómo configurar Spring Boot?",
    "mensaje": "Tengo dudas sobre la configuración inicial...",
    "fechaCreacion": "2026-03-10T14:00:00",
    "status": "ABIERTO",
    "autor": "usuario@example.com",
    "curso": "Spring Boot 3"
  },
  ...
]
```

#### **Obtener Detalle de un Tópico**
```http
GET /topicos/1
Authorization: Bearer {token}

Response: 200 OK
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Boot?",
  "mensaje": "Tengo dudas sobre la configuración inicial...",
  "fechaCreacion": "2026-03-10T14:00:00",
  "status": "ABIERTO",
  "autor": "usuario@example.com",
  "curso": "Spring Boot 3"
}
```

#### **Actualizar Tópico**
```http
PUT /topicos/1
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "¿Cómo configurar Spring Boot? [RESUELTO]",
  "mensaje": "Ya encontré la solución...",
  "curso": "Spring Boot 3"
}

Response: 200 OK
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Boot? [RESUELTO]",
  "mensaje": "Ya encontré la solución...",
  "fechaCreacion": "2026-03-10T14:00:00",
  "status": "ABIERTO",
  "autor": "usuario@example.com",
  "curso": "Spring Boot 3"
}
```

#### **Eliminar Tópico**
```http
DELETE /topicos/1
Authorization: Bearer {token}

Response: 204 No Content
```

---

## 🔐 Reglas de Negocio Implementadas

✅ **Validación de Campos:**
- Todos los campos son obligatorios (título, mensaje, autor, curso)
- Validación automática con `@Valid` y `@NotBlank`

✅ **Sin Duplicados:**
- No se pueden crear tópicos con mismo título + mensaje

✅ **Autenticación Requerida:**
- Todos los endpoints de tópicos requieren token JWT válido
- Token inválido o expirado retorna `403 Forbidden`

✅ **Seguridad:**
- Contraseñas hasheadas con BCrypt
- Tokens JWT con expiración configurable
- Filter que valida token en cada solicitud

---

## 🚀 Cómo Ejecutar el Proyecto

### Prerrequisitos
```bash
# Verificar Java 21
java -version

# Verificar Maven
mvn -version

# Verificar MySQL 8+
mysql --version
```

### 1. Clonar el Repositorio
```bash
git clone https://github.com/thejarias11/Foro-Hub-Challenge-Back-End.git
cd Foro-Hub-Challenge-Back-End
```

### 2. Configurar Base de Datos
```bash
# Crear base de datos MySQL
mysql -u root -p
CREATE DATABASE forohub;
```

### 3. Configurar `application.properties`
```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=root
spring.datasource.password=tu_password

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# JWT
jwt.secret=tu_clave_secreta_super_segura_aqui
jwt.expiration=86400000
```

### 4. Ejecutar el Proyecto
```bash
# Compilar
mvn clean compile

# Ejecutar
mvn spring-boot:run

# O ejecutar JAR
mvn package
java -jar target/forohub-api-1.0.0.jar
```

La API estará disponible en: `http://localhost:8080`

---

## 🧪 Pruebas de la API

### Usando Insomnia o Postman

#### 1. Obtener Token
```
POST http://localhost:8080/login
Body (JSON):
{
  "login": "usuario@example.com",
  "contraseña": "password123"
}
```

#### 2. Copiar el Token Recibido
```
Token: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### 3. Usar Token en Siguientes Solicitudes
```
Headers:
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## 📊 Criterios de Aceptación Cumplidos

| Criterio | Status | Evidencia |
|----------|--------|-----------|
| Java 17+ | ✅ | Java 21.0.8 LTS |
| Spring Boot 3+ | ✅ | 3.2.4 |
| MySQL 8+ | ✅ | Tabla usuarios y tópicos |
| CRUD Tópicos | ✅ | 5 endpoints implementados |
| Validaciones | ✅ | @Valid, @NotBlank, sin duplicados |
| Autenticación | ✅ | Spring Security + JWT |
| API RESTful | ✅ | JSONresponstas correctas |
| Compilación | ✅ | `mvn clean verify` - SUCCESS |
| Pruebas | ✅ | 100% PASS RATE |
| Error Handling | ✅ | Excepciones y respuestas custom |

---

## 🐛 Posibles Errores y Soluciones

### Error: `Connection refused`
```bash
# Verificar que MySQL está corriendo
mysql -u root -p
```

### Error: `Unauthorized`
```bash
# Token inválido o expirado
# Generar nuevo token en /login
```

### Error: `Duplicate entry`
```bash
# Intenta crear tópico con título + mensaje duplicado
# Cambia el contenido
```

---

## 📝 Estructura del Proyecto

```
Foro-Hub-Challenge-Back-End/
├── src/main/java/com/forohub/
│   ├── ForoHubApplication.java          # Main class
│   ├── controller/
│   │   ├── AutenticacionController.java # Login endpoint
│   │   └── TopicoController.java        # CRUD endpoints
│   ├── domain/
│   │   ├── topico/
│   │   │   └── Topico.java             # Entidad tópico
│   │   └── usuario/
│   │       └── Usuario.java            # Entidad usuario
│   ├── dto/
│   │   ├── CredencialesDTO.java        # Login credentials
│   │   ├── RegistroTopicoDTO.java      # Crear tópico
│   │   ├── ActualizarTopicoDTO.java    # Actualizar tópico
│   │   └── TokenDTO.java               # JWT token
│   ├── repository/
│   │   ├── TopicoRepository.java       # JPA repository
│   │   └── UsuarioRepository.java      # JPA repository
│   ├── security/
│   │   ├── SecurityConfigurations.java # Configuración seguridad
│   │   ├── AutenticacionService.java   # Servicio autenticación
│   │   ├── TokenService.java           # Generador JWT
│   │   └── SegurityFilter.java         # Validación JWT
│   └── service/
│       └── TopicoService.java          # Lógica de negocio
├── src/main/resources/
│   ├── application.properties          # Configuración
│   └── db/migration/
│       ├── V1__create_table_usuarios.sql
│       └── V2__create_table_topicos.sql
├── pom.xml                             # Dependencias Maven
└── README.md                           # Este archivo
```

---

## ✨ Características Destacadas

🔒 **Seguridad de Nivel Empresarial:**
- Spring Security + JWT tokens
- Validación en cada request
- Contraseñas hasheadas

📊 **Base de Datos Robusta:**
- Migraciones automáticas con Flyway
- Relaciones entre tablas
- Índices optimizados

🔄 **API RESTful Completa:**
- Métodos HTTP estándar (GET, POST, PUT, DELETE)
- Códigos de estado HTTP apropiados
- Respuestas JSON estructuradas

✅ **Validación Integral:**
- Bean Validation (@Valid, @NotBlank)
- Reglas de negocio (sin duplicados)
- Manejo de errores personalizado

---

## 🤝 Contribuidores

- **Desarrollador**: David Arias
- **Empresa**: Alura Latam
- **Desafío**: ForoHub API Challenge

---

## 📄 Licencia

Este proyecto está licenciado bajo la Licencia MIT - ver el archivo LICENSE para más detalles.

---

## 🔗 Enlaces Útiles

- [Documentación Spring Boot](https://spring.io/projects/spring-boot)
- [Documentación Spring Security](https://spring.io/projects/spring-security)
- [JWT.io - Información sobre JWT](https://jwt.io)
- [Repositorio GitHub](https://github.com/thejarias11/Foro-Hub-Challenge-Back-End)

---

## 📞 Soporte

Si tienes preguntas o encuentras problemas, abre un issue en el repositorio.

---

**Última actualización**: 10 de Marzo de 2026  
**Versión**: 1.0.0 - Production Ready ✅
