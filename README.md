# Reto Técnico - Automatización JQueryUI (Screenplay)

## 📋 Descripción

Proyecto de automatización para el manejo de calendarios en JQueryUI, desarrollado bajo el patrón de diseño Screenplay,
utilizando Serenity BDD, Gradle y Java.

## 🛠️ Prerrequisitos

* Java: JDK 17 o superior.
* IDE: IntelliJ IDEA.
* Gradle: 8.x (gestionado por el Wrapper incluido).

## 📝 Escenario de Prueba (Gherkin)

El reto consiste en la automatización del siguiente flujo de negocio bajo el estándar BDD:

Escenario: Selección exitosa de fecha en calendario

* Dado que el usuario se encuentra en la sección de Datepicker de JQueryUI
* Cuando selecciona una fecha específica del calendario
* Entonces debería visualizar la fecha seleccionada en el campo de texto

## 🏗️ Estructura del Proyecto (Screenplay)

* Tasks: Lógica de las acciones (Ej: SelectDateTask.java).
* UserInterface: Mapeo de elementos web (Ej: DatepickerUI.java).
* Questions: Verificaciones y aserciones (Ej: TheDateFormat.java).
* StepDefinitions: Unión entre el escenario y la lógica Java.

## 🚀 Repositorio

* URL: [https://github.com/dabo32/Proyecto-SQA-Reto_Tecnico](https://github.com/dabo32/Proyecto-SQA-Reto_Tecnico)
* Contacto: dasabo30@gmail.com
* Entregar a: gestion.conocimiento@sqasa.co

## 📊 Informe de Calidad (SonarQube)/Serenity

Se realizó el análisis estático de código obteniendo los siguientes resultados:

* Estado: PASSED ✅
* Deuda Técnica: 0h (Código limpio)
* Duplicaciones: 0.0%
* Issues: 0 (Bugs/Vulnerabilidades)

> Nota: Las evidencias visuales del Dashboard de SonarQube se encuentran adjuntas en la carpeta
> src/test/resources/evidence de este repositorio.
> ![Reporte de SonarQube](src/test/resources/evidence/sonarqube_report_fisrt.png)

## Serenity
> ![Reporte de Serenity](src/test/resources/evidence/serenity_dashboard_overview.png)
> ![Reporte de Serenity](src/test/resources/evidence/serenity_key_statistics.png)
> ![Reporte de Serenity](src/test/resources/evidence/serenity_feature_coverage.png)

## 🛠️ Ejecución

Para correr las pruebas localmente:

1. ./gradlew clean test
2. ./gradlew clean test aggregate
3. El reporte de Serenity se generará en: target/site/serenity/index.html
