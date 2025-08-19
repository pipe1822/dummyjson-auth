# DummyJSON Auth Service

Este proyecto implementa una API REST en **Java 22 + Spring Boot 3** que permite:

1. Autenticar un usuario contra la API externa de [DummyJSON](https://dummyjson.com).
2. Registrar en una base de datos PostgreSQL cada autenticación válida, almacenando:
   - `username`
   - `access_token`
   - `refresh_token`
   - `fecha/hora del login`
3. Exponer un endpoint `/api/me` para consultar el usuario autenticado, validando el token desde **header Authorization** o desde **cookie HTTPOnly**.

---

## 🚀 Tecnologías utilizadas
- **Spring Boot 3**
- **Spring Web / Feign Client**
- **PostgreSQL**
- **Spring Data JPA**
- **JUnit 5 + Mockito**
- **Testcontainers (opcional para pruebas locales con PostgreSQL)**

---

## 📂 Estructura del proyecto

```
src
 └── main
     └── java
         └── co.telefonica.dummyjsonauth
             ├── auth
             │   ├── application  # Casos de uso (LoginUserUseCase)
             │   ├── domain       # Interfaces de puertos y entidades
             │   ├── dto          # DTOs de request y response
             │   ├── infrastructure
             │   │   ├── http     # Feign Client (DummyJSON)
             │   │   └── repository # Adaptador a DB
             │   └── web          # Controladores REST
             └── logging
                 └── domain       # Entidad LoginLog
```

Se sigue arquitectura hexagonal / DDD ligera para cumplir principios SOLID.

---

## ⚙️ Configuración

### Variables de entorno
Configura en tu `application.yml` o variables de entorno:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://ep-odd-river-aeqtq67x-pooler.c-2.us-east-2.aws.neon.tech/neondb?user=neondb_owner&password=npg_oXexG4m8rlhp&sslmode=require&channelBinding=require
    username: neondb_owner
    password: "nPg_0XexG4m8rlhp"
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: validate
    properties:
      hibernate:
        default_schema: dummy
    show-sql: true
    database-platform: org.hibernate.dialect.PostgreSQLDialect

dummyjson:
  base-url: https://dummyjson.com
```

---

## ▶️ Ejecución

1. Clonar el proyecto:
   ```bash
   git clone https://github.com/<tu-repo>/dummyjson-auth.git
   cd dummyjson-auth
   ```

2. Levantar PostgreSQL local (ejemplo con Docker):
   ```bash
   docker run --name dummyjson-db -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=dummyjson -p 5432:5432 -d postgres:15
   ```

3. Ejecutar el proyecto:
   ```bash
   ./mvnw spring-boot:run
   ```

La API quedará disponible en:  
👉 `http://localhost:8080/api`

---

## 👤 Usuarios de prueba

La API DummyJSON ofrece estos usuarios:  
- **username**: `kminchelle`  
- **password**: `0lelplR`

---

## 📌 Endpoints

### 🔑 Login
```bash
curl -X POST http://localhost:8080/api/login      -H "Content-Type: application/json"      -d '{"username":"kminchelle","password":"0lelplR"}'      -i
```

✔️ La respuesta incluye:  
- Body con `accessToken`, `refreshToken`, etc.  
- Cookie HTTPOnly con `accessToken`.

---

### 👤 Obtener usuario autenticado
Con **token en header**:
```bash
curl -X GET http://localhost:8080/api/me      -H "Authorization: Bearer <accessToken>"
```

Con **cookie**:
```bash
curl -X GET http://localhost:8080/api/me      --cookie "accessToken=<accessToken>"
```

---

## 🗄️ Persistencia de logins

Cada login válido se guarda en la tabla `login_log` con:
- `id` (PK)
- `username`
- `access_token`
- `refresh_token`
- `timestamp`

Ejemplo en DB:
```sql
select * from login_log;
```

---

## ✅ Pruebas

### Unitarias
Ejecutar:
```bash
./mvnw test
```

Incluyen:
- **LoginUserUseCaseTest**:  
  - Caso exitoso (login + guardar log)  
  - Manejo de errores (respuesta nula)  
  - Endpoint `/me` válido e inválido  

> ⚠️ La prueba técnica solo exige **al menos una prueba unitaria para el login**. Se incluyeron pruebas adicionales para mayor cobertura.

---

## 📝 Notas finales

- Se siguió la arquitectura hexagonal para separar casos de uso, puertos y adaptadores.
- El manejo de sesión se implementó con **cookie HTTPOnly**, más seguro que exponer el token en localStorage.
- El proyecto es fácilmente extensible para soportar **refresh token** o más endpoints.

---
