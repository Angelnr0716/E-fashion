## Descripción

<!-- Describe brevemente el cambio realizado -->

- **RF relacionado:** `RF-`
- **Issue:** Closes #

## Artefactos de diseño seguidos

- Caso de uso / Historia de usuario:
- Tablas involucradas:
- Pantalla / Ruta:

## Cómo probarlo

1. `docker compose up -d db`
2. `./mvnw clean test`
3. Pasos manuales de verificación en el navegador:

## Captura de pantalla

<!-- Adjunta una captura de la pantalla o evidencia de la prueba -->

## Definición de hecho (DoD)

- [ ] La aplicación arranca desde cero con `docker compose down -v && docker compose up --build` (o `docker compose up -d` si aún no existen migraciones).
- [ ] `./mvnw clean test` finaliza en `BUILD SUCCESS`.
- [ ] Cumple todos los criterios de aceptación del issue.
- [ ] La vista coincide con el prototipo y funciona en pantalla móvil.
- [ ] Los formularios validan los campos y muestran mensajes claros.
- [ ] No hay claves, contraseñas ni datos personales reales en el código.
- [ ] Los nombres de clases, tablas y rutas coinciden con el diseño aprobado.
