# Pet Store - Pruebas de API con Karate

Proyecto de automatización de pruebas REST para la API de [Swagger PetStore](https://petstore.swagger.io/v2) utilizando **Karate Framework**.

## Casos de prueba

| # | Escenario | Método | Endpoint |
|---|-----------|--------|----------|
| 1 | Crear un usuario | POST | /user |
| 2 | Buscar el usuario creado | GET | /user/{username} |
| 3 | Actualizar nombre y correo del usuario | PUT | /user/{username} |
| 4 | Buscar el usuario actualizado | GET | /user/{username} |
| 5 | Eliminar el usuario | DELETE | /user/{username} |

## Tecnologías

- Java 17
- Karate 1.2.0
- JUnit 5
- Gradle

## Estructura del proyecto

```
src/test/
├── java/
│   └── runners/
│       └── UserRunner.java
└── resources/
    ├── karate-config.js
    ├── co.com.petstore.certificacion/
    │   ├── feature/
    │   │   └── user/
    │   │       └── user.feature
    │   └── data/
    │       ├── createUser/
    │       │   └── createUserBody.json
    │       └── updateUser/
    │           └── UpdateUser.json
    └── logback-test.xml
```

## Ejecución

### Prerequisitos

- Java JDK 17+
- Gradle 7+

### Ejecutar las pruebas

```bash
./gradlew test
```

### Ejecutar un runner específico

```bash
./gradlew test --tests "runners.UserRunner"
```

## Reportes

Los reportes se generan automáticamente en `build/karate-reports/` después de la ejecución.

## Autor

Ejercicio de certificación - Pruebas de servicios REST.
