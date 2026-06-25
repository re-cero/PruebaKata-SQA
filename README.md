
# RetoKata-SQA · Automatización UI + API - Contact List



Suite de automatización de pruebas de regresión para la aplicación [Contact List](https://thinking-tester-contact-list.herokuapp.com), desarrollada para la Kata Semi Senior QA (API + UI).



Cubre el flujo CRUD de **usuarios** y **contactos** a nivel **UI** (Serenity BDD) y **API REST** (Rest Assured), con escenarios escritos en Gherkin.



## Stack



- Java 21

- Maven 3.9+

- Serenity BDD 4.1.4 (UI, patrón Page Object Model)

- Rest Assured 5.4.0 + json-schema-validator (API)

- Cucumber 7.15 (Gherkin) + JUnit 4

- AssertJ



## Requisitos previos



- JDK 21 instalado y configurado.

- Maven 3.9 o superior.

- Google Chrome



## Estructura

src/test/  **Código del Proyecto**

docs/  **Plan de pruebas (Excel) y reportes generados**



## Cómo ejecutar



    mvn clean verify

Al terminar, el reporte Serenity queda en:

target/site/serenity/index.html



## Solo el smoke

    mvn clean verify "-Dcucumber.filter.tags=@smoke"



## Solo API / solo UI

    mvn clean verify "-Dcucumber.filter.tags=@api
    mvn clean verify "-Dcucumber.filter.tags=@ui"



## Reproducir el defecto documentado (BUG-001)

    mvn clean verify "-Dcucumber.filter.tags=@bug"

La corrida normal excluye @bug (tags = "not @bug" en el runner) para mantener la suite verde. El escenario @bug falla a propósito: documenta el defecto como prueba de regresión que se pondrá verde cuando el backend lo corrija.

## Qué cubre

-   **15 escenarios automatizados**  (11 API + 4 UI): registro, login (UI y API), CRUD completo de contactos, casos negativos (400/401), contract test  y verificación de borrado
-   Datos únicos por corrida (email con timestamp) para no depender del estado de la BD.
-   Creación de datos vía API antes de las pruebas de UI.

## Plan de pruebas y reportes

En la carpeta  `docs/`:

-   `Plan_Pruebas_Kata_SQA.xlsx`  — plan completo, estrategia, trazabilidad, gráficos  y reporte de bugs.
-   `reporte-exitoso/index.html`  — reporte de la suite de regresión (15 verdes).
-   `reporte-bugs/index.html`  — evidencia del defecto BUG-001.

## Defecto encontrado

-   **BUG-001**: el endpoint  `POST /contacts`  acepta fechas de nacimiento no plausibles  (futuras o años imposibles como  `0001-01-01`). Esperado  `400`, obtenido  `201`.  Documentado en el plan (hoja Bugs) y automatizado como regresión (`@bug`).

## Autor

**Jhojan Cortes**
Candidato · Kata Semi Senior QA 2026

- LinkedIn: https://www.linkedin.com/in/jhojan-cortes

