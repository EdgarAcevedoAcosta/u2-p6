# U2 · Datos sensibles y cifrado en reposo en StudyVault

Ciberseguridad Aplicada 2026 · Unidad 2, Semana 7

Este proyecto se usa en dos tareas consecutivas. Las instrucciones están en la raíz:

- `Instrucciones_U2-P5.docx` — Tarea 1: exponer y auditar los datos sensibles.
- `Instrucciones_U2-P6.docx` — Tarea 2: cifrarlos en reposo sobre este mismo proyecto.

Este archivo solo describe el sistema.

## El sistema

StudyVault es una bóveda web de notas y documentos de estudio, construida con Spring Boot y
Thymeleaf, con base de datos H2 en memoria. Desde el navegador puedes listar notas, crear una
nueva y abrir su detalle.

Cada nota guarda dos datos sensibles: el **teléfono de contacto** del autor y el **contenido
privado** de la nota. Hoy ambos se guardan **en claro**.

### Pantallas y endpoints

| Ruta | Qué hace |
|---|---|
| `/` | Listado de notas y buscador por título |
| `/notes/new` | Formulario para crear una nota |
| `/notes/{id}` | Detalle de una nota |
| `/api/notes` | API que alimenta el buscador del listado |
| `/h2-console` | Consola de la base de datos (solo laboratorio) |

### Consola H2

Abre `http://localhost:8080/h2-console` con estos datos:

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:studyvault` |
| Usuario | `sa` |
| Contraseña | *(vacía)* |

> **Nota de laboratorio.** La consola H2 está habilitada solo para que puedas ver qué se guarda
> en la base. En un sistema real nunca se expone una consola de base de datos.

### Datos sembrados

Todos los datos son **ficticios**. Ningún teléfono ni contenido corresponde a una persona real.

### Código relevante

| Archivo | Contenido |
|---|---|
| `Note.java` | La entidad, con los campos sensibles |
| `NoteController.java` | La interfaz web: listar, crear, ver detalle |
| `NoteApiController.java` | La API que usa el buscador |
| `StudyVaultBaselineTest.java` | Pruebas funcionales del estado inicial |

## Cómo ejecutar

```bash
./mvnw test              # macOS y Linux
mvnw.cmd test            # Windows

./mvnw spring-boot:run
```

Luego abre `http://localhost:8080`. La primera ejecución descarga Maven y las dependencias de
Spring Boot: requiere conexión a internet. Requisitos: JDK 21 con `JAVA_HOME` apuntando a él.
