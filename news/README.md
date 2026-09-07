# 📰 News Aggregator

Agregador de noticias construido con **Java 21** y **Spring Boot 4**, que consume artículos en tiempo real de **The New York Times** y **The Guardian**, los persiste en **PostgreSQL** y expone una interfaz de consola interactiva para explorarlos.

---

## 🧠 Arquitectura — Domain-Driven Design

El proyecto sigue los principios de **DDD (Domain-Driven Design)**, organizando el código en capas con responsabilidades claras:

```
┌──────────────────────────────────────────────────────┐
│                  PRESENTATION LAYER                  │
│              Principal.java (CLI Menu)               │
├──────────────────────────────────────────────────────┤
│                 APPLICATION LAYER                    │
│         Orquesta casos de uso y flujos               │
├──────────────────────────────────────────────────────┤
│                   DOMAIN LAYER                       │
│    Articulo · Autor · Fuente (lógica de negocio)     │
├──────────────────────────────────────────────────────┤
│               INFRASTRUCTURE LAYER                   │
│   APIs externas · JPA Repositories · PostgreSQL      │
└──────────────────────────────────────────────────────┘
```

### Bounded Contexts

| Contexto | Responsabilidad |
|---|---|
| `model.nytimes` | Deserialización del JSON de NYTimes |
| `model.guardian` | Deserialización del JSON de The Guardian |
| `entity` | Entidades JPA para persistencia |
| `repository` | Acceso a datos con Spring Data JPA |
| `service` | Consumo HTTP y conversión de datos |
| `principal` | Orquestación y presentación |

---

## 🚀 Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 21 | Lenguaje principal |
| Spring Boot | 4.1.0 | Framework principal |
| Spring Data JPA | 4.1.0 | Persistencia y repositorios |
| Hibernate | 7.4.1 | ORM |
| PostgreSQL | 18 | Base de datos |
| Jackson | 2.22 | Deserialización JSON |
| HikariCP | 7.0.2 | Pool de conexiones |

---

## 🗺️ Modelo de dominio

El modelo refleja la realidad del negocio — un artículo puede tener múltiples autores y un autor puede escribir múltiples artículos:

```
┌─────────────┐       ┌──────────────────┐       ┌──────────┐
│  articulos  │       │ articulos_autores │       │  autores │
│─────────────│       │──────────────────│       │──────────│
│ id          │◄──────│ articulo_id      │──────►│ id       │
│ titulo      │       │ autor_id         │       │ nombre   │
│ descripcion │       └──────────────────┘       └──────────┘
│ tipo        │
│ url         │
│ fuente      │  ← "nytimes" | "guardian"
│ fecha_pub   │
└─────────────┘
```

La relación `@ManyToMany` entre `Articulo` y `Autor` garantiza normalización — cada autor existe una sola vez independientemente de cuántos artículos haya escrito.

---

## 📦 Estructura del proyecto

```
src/main/java/com/developer/nytimes/api/news/
│
├── entity/
│   ├── Articulo.java          # Entidad JPA — tabla articulos
│   └── Autor.java             # Entidad JPA — tabla autores
│
├── model/
│   ├── nytimes/               # DTOs para deserializar NYTimes API
│   │   ├── DatosNoticesNYTimes.java
│   │   ├── Respuesta.java
│   │   ├── Documentos.java
│   │   ├── Original.java
│   │   ├── Titular.java
│   │   └── NoticesNYTimes.java
│   │
│   └── guardian/              # DTOs para deserializar Guardian API
│       ├── DatosTGuardian.java
│       ├── RespuestaTGuardian.java
│       ├── ResultadoTGuardian.java
│       ├── Campos.java
│       ├── Etiquetas.java
│       └── NoticesTGuardian.java
│
├── repository/
│   ├── NewsRepository.java    # CRUD + queries para articulos
│   └── AutorRepository.java   # CRUD + búsqueda por nombre
│
├── service/
│   ├── ConsumoAPI.java        # Cliente HTTP con java.net.http
│   ├── ConvierteDatos.java    # Deserialización genérica con Jackson
│   └── IConvierteDatos.java   # Contrato de la interfaz
│
├── principal/
│   └── Principal.java         # Menú interactivo CLI
│
└── NewsApplication.java       # Entry point — Spring Boot + CommandLineRunner
```

---

## ⚙️ Configuración

Crea el archivo `src/main/resources/application.properties` basándote en la siguiente plantilla:

```properties
spring.application.name=news

# Base de datos
spring.datasource.url=jdbc:postgresql://localhost:5432/TU_BD
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# API Keys
nytimes.api.key=TU_KEY_NYTIMES
guardian.api.key=TU_KEY_GUARDIAN
```

### Obtén tus API Keys

| API | URL |
|---|---|
| New York Times | https://developer.nytimes.com |
| The Guardian | https://open-platform.theguardian.com |

---

## 🗄️ Base de datos

El proyecto usa `ddl-auto=update` — Hibernate crea las tablas automáticamente al iniciar. Solo necesitas crear la base de datos:

```sql
CREATE DATABASE news;
```

Para consultar artículos con sus autores:

```sql
SELECT a.titulo, au.nombre AS autor, a.fuente, a.fecha_publicacion
FROM articulos a
JOIN articulos_autores aa ON a.id = aa.articulo_id
JOIN autores au ON au.id = aa.autor_id
ORDER BY a.fecha_publicacion DESC;
```

---

## 🖥️ Funcionalidades

```
1 - Buscar artículos por tema
    └── Consulta ambas APIs simultáneamente
    └── Normaliza y persiste artículos y autores en PostgreSQL
    └── Evita duplicados de autores con findByNombre()

2 - Mostrar artículos encontrados en New York Times
    └── Lista acumulada de la sesión ordenada alfabéticamente

3 - Mostrar artículos encontrados en The Guardian
    └── Lista acumulada de la sesión ordenada alfabéticamente

4 - Mostrar artículos guardados en la BD
    └── Consulta directa a PostgreSQL con todos los registros

5 - Buscar artículos por título
    └── Delivery query con findByTituloContainsIgnoreCase()
    └── Búsqueda case-insensitive por palabra clave

9 - Salir
```

---

## 🔍 Patrones implementados

- **DTO Pattern** — Records de Java para deserializar JSON sin contaminar el dominio
- **Repository Pattern** — Abstracción del acceso a datos con Spring Data JPA
- **Constructor Injection** — Inyección de dependencias sin acoplar a Spring en `Principal`
- **Derived Queries** — Spring Data genera SQL automáticamente a partir del nombre del método
- **Normalization** — Relación `@ManyToMany` evita duplicación de autores entre fuentes

---

## 👨‍💻 Autor

**Juan Gómez** — [@juanchin0](https://github.com/juanchin0)

Estudiante de Ingeniería en TIC en Instituto Tecnológico de Tláhuac II | Backend Developer en formación

---

## 📄 Licencia

MIT
