# Demoblaze - Automatización de UI con Selenium y Cucumber

Proyecto de automatización de pruebas end-to-end (E2E) para la tienda [Demoblaze](https://www.demoblaze.com/) utilizando **Selenium WebDriver**, **Cucumber** y **JUnit 5**.

## Casos de prueba

| #  | Escenario       | Descripción de la acción                          |
|----|-----------------|---------------------------------------------------|
| 1  | Navegación      | Acceso a la página de inicio de Demoblaze         |
| 2  | Selección       | Agregar múltiples productos al carrito de compras |
| 3  | Visualización   | Verificación de los productos en el carrito       |
| 4  | Compra          | Completar formulario de pago y finalizar pedido   |

## Tecnologías

- Java 17
- Selenium WebDriver, Cucumber (BDD)
- JUnit 5
- Gradle

## Estructura del proyecto

```
src/
└── test/
    ├── java/
    │   ├── page/
    │   ├── runners/
    │   ├── steps/
    │   └── utilities/
    └── resources/
        └── features/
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
./gradlew test --tests "runners.TestRunner"
```

## Reportes

Los reportes se generan automáticamente en `build/reports/tests/cucumber.html/index.html` después de la ejecución.

## Autor

Felipe Maca

Ejercicio de certificación - Automatización de Pruebas Web E2E (Selenium + Cucumber).
