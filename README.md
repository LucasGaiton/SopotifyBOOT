# TP6 — Aplicación Web CRUD con Spring Boot

**Laboratorio de Programación · UNPA UARG**  
Analista de Sistemas / Licenciatura en Sistemas · Junio 2026

---

## Descripción

Aplicación web dinámica con arquitectura **MVC** desarrollada en **Spring Boot**, que implementa un CRUD completo (Crear, Leer, Actualizar y Eliminar) para la gestión de Playlists al estilo Spotify.

---

## 🛠️ Tecnologías

| Categoría | Tecnología |
|---|---|
| Lenguaje | Java 17+ |
| Framework | Spring Boot (MVC + Data JPA) |
| Vistas | Thymeleaf |
| Base de datos | MySQL |
| Dependencias | Maven (`pom.xml`) |
| Frontend | Bootstrap 5, CSS3, JavaScript |

---

## 📋 Actividades

**Actividad 1 — Configuración inicial**  
Entorno en Eclipse JEE / VS Code, proyecto via Spring Initializr y creación de la base de datos con persistencia automática mediante JPA.

**Actividad 2 — Lógica CRUD**  
Desarrollo del controlador, repositorio y servicios para las operaciones CRUD de la entidad principal.

**Actividad 3 — Relación One-to-Many**  
Tabla secundaria vinculando Playlists con sus Géneros Musicales mediante una relación uno a muchos.

---

## 📂 Estructura del proyecto

```
src/
├── main/
│   ├── java/
│   │   └── (Controller · Service · Repository · Entity)
│   └── resources/
│       ├── templates/       # Vistas HTML con Thymeleaf
│       ├── static/          # CSS, JS e imágenes
│       └── application.properties
```

---

## 📝 Estándares de codificación

- **Nomenclatura:** `camelCase` para métodos y variables · `PascalCase` para clases.
- **Prefijos mnemotécnicos:** según tipo de dato (ej: `strTitulo`, `intTemas`).
- **Indentación:** 4 espacios.

---

## Autor

**Lucas Emanuel Gaitón**
