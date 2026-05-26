# UCO Parking - Backend

## Stack
- Java 21 + Spring Boot 3.3.5
- Arquitectura Hexagonal por features
- PostgreSQL + Redis + Auth0
- Docker + WAF OWASP ModSecurity + GitHub Actions CI/CD

## Estructura del proyecto

```
src/main/java/co/edu/uco/ucoparking/
├── initializer/                          → Main Application
├── crosscutting/
│   ├── exception/                        → UcoParkingException
│   ├── helper/                           → TextHelper, EmailHelper, UUIDHelper, ObjectHelper
│   ├── messagescatalog/                  → MessagesEnum (catálogo centralizado)
│   └── specification/                    → Specification pattern
├── domain/model/                         → Student, ParkingSpace, Reservation, enums
├── application/
│   ├── outputport/                       → StudentOutputPort, ParkingSpaceOutputPort, ReservationOutputPort
│   └── usecase/validator/                → Validator<T> (interfaz base)
├── features/
│   ├── student/
│   │   └── registernewstudent/
│   │       └── application/
│   │           ├── inputport/            → Input, DTO, Mapper, Interactor
│   │           └── usecase/              → UseCase, Domain, Impl, Mapper, Validator
│   ├── parkingspace/
│   │   └── createnewspace/...
│   └── reservation/
│       ├── requestreservation/...
│       ├── approvereservation/...
│       ├── rejectreservation/...
│       └── releasereservation/...
└── infrastructure/
    ├── config/                           → SecurityConfig, RedisConfig, CorsConfig
    ├── entrypoint/rest/                  → StudentController, ParkingSpaceController, ReservationController, GlobalExceptionHandler
    └── persistence/
        ├── mapper/                       → StudentMapperJPA, ParkingSpaceMapperJPA, ReservationMapperJPA
        └── repository/
            ├── sql/entity/               → StudentJPAEntity, ParkingSpaceJPAEntity, ReservationJPAEntity
            ├── sql/                      → JpaRepository interfaces
            └── adapter/sql/jpa/          → StudentRepositoryJpaAdapter, ParkingSpaceRepositoryJpaAdapter, ReservationRepositoryJpaAdapter
```

## Variables de entorno

| Variable | Descripción | Default |
|---|---|---|
| `DB_URL` | URL PostgreSQL | `jdbc:postgresql://localhost:5432/ucoparking` |
| `DB_USERNAME` | Usuario BD | `postgres` |
| `DB_PASSWORD` | Contraseña BD | `postgres` |
| `REDIS_HOST` | Host Redis | `localhost` |
| `REDIS_PORT` | Puerto Redis | `6379` |
| `AUTH0_ISSUER_URI` | URI del tenant Auth0 | — |
| `AUTH0_AUDIENCE` | Audiencia Auth0 | `https://ucoparking.api` |
| `CORS_ORIGINS` | Orígenes permitidos | `http://localhost:4200` |

## Levantar con Docker

```bash
# Crea un archivo .env con tus valores de Auth0
echo "AUTH0_ISSUER_URI=https://tu-tenant.auth0.com/" > .env
echo "AUTH0_AUDIENCE=https://ucoparking.api" >> .env

docker-compose up --build
```

El tráfico entra por el WAF en el puerto **80** y este lo redirige al backend en el **8080**.

## API Endpoints

### Estudiantes `/api/v1/students`
| Método | Endpoint | Auth |
|---|---|---|
| POST | `/` | Público |
| GET | `/` | Autenticado |
| GET | `/{id}` | Autenticado |

### Espacios `/api/v1/spaces`
| Método | Endpoint | Auth |
|---|---|---|
| POST | `/` | SCOPE: admin |
| GET | `/` | Público |
| GET | `/available` | Público |

### Reservas `/api/v1/reservations`
| Método | Endpoint | Auth |
|---|---|---|
| POST | `/` | Autenticado |
| GET | `/` | SCOPE: admin |
| GET | `/pending` | SCOPE: admin |
| GET | `/{id}` | Autenticado |
| PATCH | `/{id}/approve` | SCOPE: admin |
| PATCH | `/{id}/reject` | SCOPE: admin |
| PATCH | `/{id}/release` | Autenticado |

## Estados de un espacio

```
AVAILABLE ──(estudiante solicita)──► PENDING
PENDING   ──(admin aprueba)────────► OCCUPIED
PENDING   ──(admin rechaza)────────► AVAILABLE
OCCUPIED  ──(estudiante libera)────► AVAILABLE
```

## Auth0 - Configuración mínima

1. Crear una **API** en Auth0 con audience `https://ucoparking.api`
2. Crear una **aplicación SPA** para el frontend Angular
3. Crear permisos en la API: `admin`, `read:students`
4. Asignar permisos al rol administrador desde el dashboard de Auth0
