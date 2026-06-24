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

## 📂 Scripts sql para cargar la base de datos



```
-- ── Tabla: generos ────────────────────────────────────────
-- Se insertan primero porque playlists depende de sus IDs (FK)

INSERT INTO generos (nombre) VALUES ('Rock');
INSERT INTO generos (nombre) VALUES ('Pop');
INSERT INTO generos (nombre) VALUES ('Jazz');
INSERT INTO generos (nombre) VALUES ('Electrónica');
INSERT INTO generos (nombre) VALUES ('Hip-Hop');
INSERT INTO generos (nombre) VALUES ('Clásica');
INSERT INTO generos (nombre) VALUES ('Reggaeton');
INSERT INTO generos (nombre) VALUES ('Metal');

-- ── Tabla: playlists ──────────────────────────────────────
-- genero_id referencia el id de la tabla generos
-- (1=Rock, 2=Pop, 3=Jazz, 4=Electrónica, 5=Hip-Hop, 6=Clásica, 7=Reggaeton, 8=Metal)

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Rock Clásico 90s', 'Nirvana', 12, 48.50, 1);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Éxitos del Verano', 'Varios Artistas', 20, 72.30, 2);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Jazz en la Noche', 'Miles Davis', 8, 55.10, 3);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Deep House Vibes', 'Calvin Harris', 15, 90.00, 4);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Golden Era Hip-Hop', 'Notorious B.I.G', 18, 67.45, 5);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Beethoven Essentials', 'Berlín Philharmonic', 6, 120.00, 6);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Perreo Mix 2024', 'Bad Bunny', 25, 85.20, 7);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Thrash Metal Classics', 'Metallica', 10, 52.30, 8);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Rock Nacional Argento', 'Soda Stereo', 14, 58.40, 1);

INSERT INTO playlists (titulo, interprete, cantidad_temas, duracion_total, genero_id) 
VALUES ('Lofi Hip-Hop Study', 'ChilledCow', 30, 110.00, 5);
```

---

## 📝 Estándares de codificación

- **Nomenclatura:** `camelCase` para métodos y variables · `PascalCase` para clases.
- **Prefijos mnemotécnicos:** según tipo de dato (ej: `strTitulo`, `intTemas`).
- **Indentación:** 4 espacios.

---

## Autor

**Lucas Emanuel Gaitón**
