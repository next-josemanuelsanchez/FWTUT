# 🔀 Pull Request hacia Main

> **Importante**: Esta plantilla se aplica para PRs hacia la rama `main` desde `release/*` o `hotfix/*`

---

## Descripción del PR

### Resumen de los cambios
<!-- Explica brevemente qué cambios introduce este PR y por qué son necesarios -->



### Tipo de modificación
- [ ] Bug fix (corrección de error)
- [ ] Nueva funcionalidad
- [ ] Refactorización
- [ ] Documentación
- [ ] Hotfix (corrección urgente en producción)
- [ ] Release (nueva versión)
- [ ] Mejora de rendimiento
- [ ] Seguridad
- [ ] Cambios de UI/UX
- [ ] Otro (especificar): _______________________

### Rama de origen
- [ ] `release/*` (nueva versión planificada)
- [ ] `hotfix/*` (corrección urgente)

### Módulos afectados
<!-- Marca los módulos del monorepo que se ven afectados por este PR -->
- [ ] Backend: _______________
- [ ] Frontend: _______________
- [ ] Batch: _______________
- [ ] Base de datos: _______________
- [ ] Infraestructura
- [ ] Documentación/Specs
- [ ] Otro: _______________

---

## Detalles de la Implementación

### Pasos realizados
<!-- Enumera los pasos principales realizados para implementar los cambios -->

1. 
2. 
3. 

### Archivos modificados principales
<!-- Lista los archivos más relevantes que han sido modificados -->

- 
- 
- 

### Dependencias añadidas/actualizadas
<!-- Si has añadido o actualizado dependencias, listalas aquí -->

- 

---

## Validación y Testing

### Tests realizados
- [ ] Tests unitarios ejecutados correctamente
- [ ] Tests de integración ejecutados correctamente
- [ ] Tests end-to-end ejecutados correctamente
- [ ] Pruebas manuales realizadas
- [ ] Validación de regresión completada

### Entornos de prueba
- [ ] Desarrollo (local)
- [ ] Pre-producción

### Cobertura de código
<!-- Si aplica, indica si se cumple el threshold de cobertura definido en modules.json -->
- [ ] Cumple con el threshold de cobertura definido
- [ ] N/A (no aplica cobertura para estos cambios)

---

## Validación de CI/CD

- [ ] Todos los workflows de CI se han ejecutado correctamente en la rama de origen
- [ ] Build exitoso para todos los módulos afectados
- [ ] Análisis de código estático (linting) pasado
- [ ] Análisis de seguridad pasado
- [ ] No hay vulnerabilidades críticas detectadas

---

## Checklist del Autor

Antes de solicitar la revisión, confirma que:

- [ ] El código sigue los estándares y convenciones del proyecto
- [ ] He seguido Conventional Commits en mis mensajes de commit
- [ ] He actualizado la documentación correspondiente (si aplica)
- [ ] He actualizado las especificaciones en `specs/` (si aplica)
- [ ] No he incluido archivos temporales, de configuración personal o innecesarios
- [ ] He probado los cambios en un entorno local
- [ ] He revisado el código yo mismo antes de solicitarlo a otros
- [ ] No hay código comentado o debug statements sin justificación
- [ ] He considerado el impacto en otros módulos del monorepo

---

## Checklist para el Revisor

El revisor debe verificar:

- [ ] El código cumple con los estándares y mejores prácticas del proyecto
- [ ] La lógica de negocio es correcta y está alineada con las specs
- [ ] No hay problemas de seguridad evidentes
- [ ] El código es mantenible y está bien estructurado
- [ ] Los tests son adecuados y suficientes
- [ ] La documentación está actualizada y es clara
- [ ] No hay archivos innecesarios o temporales
- [ ] Los cambios son coherentes con la arquitectura existente
- [ ] El impacto en otros módulos ha sido evaluado
- [ ] El PR está listo para merge

---

## Referencias

### Issues relacionados
<!-- Enlaza los issues de GitHub que este PR resuelve o afecta -->
- Closes #
- Relates to #

### PRs relacionados
<!-- Si este PR está relacionado con otros PRs, enlázalos aquí -->
- 

### Documentación adicional
<!-- Enlaces a documentación externa, ADRs, specs, etc. -->
- 

---

## Impacto y Consideraciones

### Breaking Changes
- [ ] Este PR introduce breaking changes

<!-- Si hay breaking changes, descríbelos detalladamente -->
<details>
<summary>Detalles de Breaking Changes</summary>



</details>

### Migraciones necesarias
- [ ] Requiere migraciones de base de datos
- [ ] Requiere cambios en configuración
- [ ] Requiere actualización de dependencias en otros sistemas

<!-- Si requiere migraciones, describe los pasos necesarios -->
<details>
<summary>Pasos de migración</summary>



</details>

### Rollback
<!-- Describe cómo hacer rollback de estos cambios en caso de problemas en producción -->



---

## Versionado

### Incremento de versión
Según los cambios introducidos, indica qué tipo de incremento de versión corresponde (Semantic Versioning):

- [ ] MAJOR (cambios incompatibles con versiones anteriores)
- [ ] MINOR (nueva funcionalidad compatible)
- [ ] PATCH (correcciones de bugs)

### Versión propuesta
<!-- Indica la nueva versión para cada módulo afectado -->
- Módulo `___________`: `v_._._` → `v_._._`
- Módulo `___________`: `v_._._` → `v_._._`

---

## Notas Adicionales

<!-- Cualquier información adicional que consideres relevante para los revisores -->



---

> ⚠️ **Recordatorio**: Asegúrate de que todos los workflows de CI/CD han pasado correctamente antes de solicitar la revisión final. No se aceptarán PRs con fallos en CI/CD hacia la rama `main`.
