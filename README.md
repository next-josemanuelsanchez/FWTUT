# 📦 FWTUT — Framework Tutorial sin Requerimientos Especiales de Despliegue

Repositorio **monorepo** para el sistema FWTUT del Ayuntamiento de Madrid (IAM), diseñado para gestionar todos los subsistemas (frontend, backend, procesos batch, bibliotecas compartidas e infraestructura GitOps) dentro de un único repositorio, con control de versiones y pipelines de CI/CD independientes para cada módulo.

## 📋 Tabla de Contenidos

- [Estructura del Repositorio](#-estructura-del-repositorio)
- [Gestión de Infraestructura y GitOps](#%EF%B8%8F-gesti%C3%B3n-de-infraestructura-y-gitops)
  - [Fuentes de Verdad](#fuentes-de-verdad)
  - [Organización de los Repositorios](#organizaci%C3%B3n-de-los-repositorios)
  - [Plataforma Argo CD](#plataforma-argo-cd)
- [Configuración de Módulos](#-configuraci%C3%B3n-de-m%C3%B3dulos)
- [Metodología y Workflows](#-metodolog%C3%ADa-y-workflows)
- [Control de Versiones](#-control-de-versiones)
- [Flujo de Trabajo GitFlow](#-flujo-de-trabajo-gitflow)
- [Guía de Uso](#-gu%C3%ADa-de-uso)

---

## 📁 Estructura del Repositorio

```text
.
├── construccion/          # Código fuente de todos los subsistemas
│   ├── agents/           # Agentes en caso de sistemas basados en IA
│   ├── apis/             # Definiciones/contratos de APIs
│   ├── back/             # Módulos backend (Java o Node)
│   ├── front/            # Módulos frontend (Node o Flutter)
│   ├── libs/
│   │   ├── libback/      # Bibliotecas compartidas de backend
│   │   └── libfront/     # Bibliotecas compartidas de frontend
│   ├── batch/            # Fuera del detector actual de módulos de GCICD
│   └── db/               # Fuera del detector actual de módulos de GCICD
├── specs/                # Especificaciones para metodología SDD (Spec-Driven Development)
│   └── arquitectura/     # Documentación de arquitectura
├── docs/                 # Documentación general del proyecto
├── entrada/              # Ficheros de entrada (datasets, catálogos, cargas masivas, etc.)
├── infraestructura/      # Configuraciones de infraestructura (GitOps, Kubernetes, Argo CD, IaC)
│   ├── argocd/           # Definiciones de proyectos y conjuntos de aplicaciones Argo CD
│   │   ├── apps/         # Declaración de ApplicationSets/AppProjects por entorno de aplicación
│   │   │   ├── des/      # Entorno de Desarrollo
│   │   │   ├── pre/      # Entorno de Preproducción
│   │   │   └── pro/      # Entorno de Producción
│   │   └── devops/       # Declaración de aplicaciones DevOps de infraestructura
│   │       ├── des/      # Entorno de Desarrollo
│   │       └── pro/      # Entorno de Producción
│   └── kubernetes/       # Manifiestos de despliegue en clústeres de Kubernetes
│       ├── apps/         # Manifiestos, Charts/Values de aplicaciones por entorno
│       │   ├── des/      # Entorno de Desarrollo
│       │   ├── pre/      # Entorno de Preproducción
│       │   └── pro/      # Entorno de Producción
│       └── devops/       # Manifiestos de herramientas de plataforma y DevOps
│           ├── des/      # Entorno de Desarrollo
│           └── pro/      # Entorno de Producción
│               └── templates/ # Plantillas reutilizables de manifiestos
├── tests/                # Tests de integración, end-to-end y otros tests cross-módulo
├── .github/              # Adaptadores de CI/CD y configuración del repositorio
│   ├── workflows/        # Workflows de CI/CD (integracion, api, release, deploy)
│   ├── CMDB.yaml         # Mapeo ruta de módulo → tecnología/versión, usado por GCICD
│   ├── CODEOWNERS        # Revisores obligatorios por path
│   └── pull_request_template.md  # Plantilla de PR hacia main
├── modules.json          # Metadatos descriptivos de módulos de la plantilla
├── cliff.toml            # Configuración de git-cliff para generación de CHANGELOGs
└── CHANGELOG.md          # Historial de versiones de cada subsistema
```

### 📂 Descripción de Carpetas Principales

#### ``construccion/``

Carpeta principal que contiene todo el código fuente de los subsistemas. Está organizada por tipo de módulo:

- **``agents/``** — Agentes en caso de que sea un sistema tipo IA y se requieran (asistentes, flujos agénticos, herramientas o integración con LLMs)
- **``apis/``** — Contratos/definiciones de API (OpenAPI, AsyncAPI, etc.) versionados de forma independiente
- **``back/``** — Módulos backend (APIs REST, microservicios, etc.)
- **``batch/``** — Procesos batch, jobs programados, scripts de procesamiento
- **``db/``** — Scripts de base de datos, migraciones, schemas, stored procedures
- **``front/``** — Aplicaciones frontend (web, mobile, admin panels, etc.)

GCICD detecta módulos de aplicación en `construccion/back/<módulo>` y `construccion/front/<módulo>`, y bibliotecas compartidas en `construccion/libs/libback/<biblioteca>` y `construccion/libs/libfront/<biblioteca>`. Las carpetas `agents`, `batch` y `db` no forman parte del detector de módulos actual. Los cambios de API se gestionan además con el workflow específico de APIs.

#### ``specs/``

Contiene las especificaciones técnicas y funcionales del proyecto. Se utiliza para implementar una metodología SDD (Spec-Driven Development) con agentes de IA, donde los cambios en el código fuente se planifican y controlan directamente a través de estas especificaciones.

- **``arquitectura/``** — Diagramas, decisiones arquitectónicas (ADRs), documentación de alto nivel

#### ``docs/``

Documentación general del proyecto: guías de usuario, manuales técnicos, documentación de APIs, etc.

#### ``infraestructura/``

Configuraciones de infraestructura como código (IaC), archivos Docker, manifiestos de Kubernetes, configuraciones de Argo CD, scripts de despliegue, etc. Su estructura está preparada para soportar un modelo GitOps por entornos (``des``, ``pre``, ``pro``).

#### ``tests/``

Tests que abarcan múltiples módulos: tests de integración end-to-end, tests de carga, tests de seguridad, etc. Los tests unitarios específicos de cada módulo deben situarse dentro de su propio módulo en ``construccion/``.

#### ``.github/``

Configuración de GitHub:

- **``workflows/``** — Workflows de CI/CD gestionados desde un repositorio externo. Esto limita la capacidad de edición de los desarrolladores sobre los pipelines de CI/CD, asegurando la coherencia y seguridad del proceso.
- **``CMDB.yaml``** — Mapea las rutas de módulos y librerías a ``tech``/``version``. GCICD lo consulta para compilar módulos cambiados y falla si una ruta detectada no está dada de alta. La plantilla incluye un mapa vacío que debe completarse para cada proyecto.
- **``order.json``** (opcional) — Permite declarar el orden de compilación de módulos y librerías que dependen de otros.
- **``CODEOWNERS``** — Define los propietarios de código para revisiones automáticas. En esta plantilla protege ``/.github/`` (equipo DevOps) y ``/infraestructura/`` (equipo de Arquitectura), reforzando a nivel de repositorio que solo esos equipos pueden aprobar cambios en workflows e infraestructura.
- **``pull_request_template.md``** — Plantilla que se aplica automáticamente a los PRs hacia ``main``. Incluye secciones de resumen de cambios, tipo de modificación, módulos afectados (según ``modules.json``), testing realizado, cobertura de código y checklist de validación de CI/CD.

#### ``entrada/``

Almacén de ficheros de entrada del proyecto: datasets iniciales, ficheros de configuración externos, catálogos, ficheros de carga masiva, y cualquier otro artefacto que sirva como input para los procesos del sistema.

---

## 🛠️ Gestión de Infraestructura y GitOps

El despliegue y reconciliación de la infraestructura se realiza bajo el paradigma GitOps utilizando Argo CD como orquestador de estado deseado en los clústeres de Kubernetes (AKS).

### Fuentes de Verdad

A continuación se detallan la responsabilidad y la fuente de verdad correspondientes a cada componente de la plataforma:

| Componente | Responsabilidad | Fuente de verdad |
|---|---|---|
| Repositorio de plataforma | Instalación y configuración de Argo CD por entorno | `infraestructura/kubernetes/<entorno>` |
| Repositorio de aplicación | Manifiestos, chart y configuración del entorno | Path o values de `<entorno>` bajo `infraestructura/` |
| AppProject | Orígenes y destinos locales autorizados | Git |
| ApplicationSet | Inventario y plantilla de aplicaciones del entorno | Git |
| Argo CD | Reconciliación y estado operativo del cluster local | Git y API de Kubernetes |
| AKS | Ejecución de los workloads del entorno | Estado aplicado por la instancia Argo CD local |

### Organización de los Repositorios

La estructura dentro de la carpeta ``infraestructura/`` se organiza en dos ejes principales (``argocd`` y ``kubernetes``):

```text
infraestructura/
├── argocd/
│   └── <tipo>/
│       └── <entorno>/
│           ├── appproject.yaml
│           └── applicationset.yaml
└── kubernetes/
    └── <componente>/
        └── <entorno>/
```

En ``modules.json``, ``tech_stack`` puede describir el framework (por ejemplo, ``spring-boot`` o ``angular``); en ``CMDB.yaml``, ``tech`` debe ser el tipo de pipeline admitido por GCICD (``java``, ``node`` o ``flutter``).

Los repositorios de aplicación pueden contener manifiestos YAML ad hoc o charts Helm. Cada elemento del ApplicationSet debe apuntar exclusivamente al path de estado deseado de su entorno. 

La instancia de Argo CD de cada clúster consume únicamente los manifiestos o values de ese entorno. En la implementación de referencia, ``<entorno>`` corresponde a ``pro`` (pudiendo ser también ``des`` o ``pre``). Kustomize queda reservado a la gestión de la propia plataforma Argo CD si se adopta.

---

### Plataforma Argo CD

#### Instalación y Actualización

La carpeta ``infraestructura/kubernetes/pro`` (o el entorno correspondiente) contiene recursos numerados que establecen el orden lógico de instalación y despliegue del operador:

1. Namespace de Argo CD.
2. CRDs de Application, ApplicationSet, AppProject y del operador.
3. Cuentas de servicio y RBAC de Kubernetes.
4. Configuración y servicios del operador.
5. Deployment del Argo CD Operator.
6. Recurso ArgoCD que hace que el operador materialice la instancia.

---

## ⚙️ Configuración de Módulos

El archivo ``modules.json`` define todos los módulos del monorepo con su configuración específica:

```json
{
  "modules": {
    "construccion/back/mod1": {
      "tech_stack": "spring-boot",
      "tech_version": "21",
      "module_type": "back",
      "coverage_threshold": 80,
      "description": "Módulo backend principal (API REST)"
    },
    "construccion/front/web": {
      "tech_stack": "angular",
      "tech_version": "20",
      "module_type": "front",
      "coverage_threshold": 70,
      "description": "Aplicación frontend web principal"
    }
  }
}
```

### 🏷️ ``.github/CMDB.yaml``

Además de ``modules.json``, ``.github/CMDB.yaml`` define por cada módulo o librería su ``tech`` y ``version``. GCICD admite actualmente ``java``, ``node`` y ``flutter``. Las rutas deben coincidir con la estructura detectada por GCICD:

```yaml
modules:
  - construccion/back/mod1:
      tech: java
      version: '21'
```

``modules.json`` contiene metadatos descriptivos de la plantilla; no es la fuente que consulta GCICD al resolver el build. La CMDB YAML es necesaria para cada módulo detectado. Las APIs se detectan bajo ``construccion/apis`` y no se registran como módulos Java/Node en este mapa.

### 🛠️ Personalización de Módulos

#### Eliminar módulos no necesarios

Si tu proyecto no necesita algún tipo de módulo (por ejemplo, no tienes batch o bases de datos), puedes:
1. Eliminar la carpeta correspondiente en ``construccion/``
2. Eliminar las entradas relacionadas en ``modules.json``

#### Añadir múltiples módulos del mismo tipo

Si tienes varios subsistemas del mismo tipo, puedes duplicar las carpetas y configuraciones:

**Ejemplo:** Si tienes dos backends llamados ``users-api`` y ``orders-api``:

1. Crea las carpetas: ``construccion/back/users-api/`` y ``construccion/back/orders-api/``
2. Añade ambos en ``modules.json``:
```json
{
  "modules": {
    "construccion/back/users-api": {
      "tech_stack": "spring-boot",
      "module_type": "back",
      "description": "API de gestión de usuarios"
    },
    "construccion/back/orders-api": {
      "tech_stack": "node",
      "module_type": "back",
      "description": "API de gestión de pedidos"
    }
  }
}
```

---

## 🔄 Metodología y Workflows

### CI/CD reutilizable de GCICD

Los workflows locales deciden cuándo llamar a los workflows reutilizables de ``IAM/GCICD``. La lógica de compilación, análisis, publicación y despliegue vive en GCICD; los repositorios consumidores mantienen estos adaptadores y su configuración de módulos.

### Workflows Disponibles

Cada workflow del repositorio invoca el pipeline reutilizable equivalente alojado en ``IAM/GCICD``:

| Workflow | Disparador | Pipeline invocado |
|---|---|---|
| `integracion.yml` | Push a `develop`, `release/**` o `hotfix/**` | `IAM/GCICD/.github/workflows/integracion.yml` |
| `api.yaml` | Push a ramas de trabajo o `main` con cambios en `construccion/apis/**` | `IAM/GCICD/.github/workflows/api.yaml` |
| `release.yml` | Push a `main` | `IAM/GCICD/.github/workflows/release.yml` |
| `deploy.yml` | Manual (`workflow_dispatch`), con tecnología, entorno, versión y proyecto | `IAM/GCICD/.github/workflows/cd.yml` o `cd-flutter.yml` |

El workflow de integración delega a GCICD la detección de módulos cambiados; el repositorio pasa el nombre de la rama y, opcionalmente, el cluster de Argo CD. GCICD lee ``.github/CMDB.yaml`` y, si existe, ``.github/order.json``. La release se ejecuta al llegar a ``main``: etiqueta cada módulo afectado y crea una GitHub Release; no reconstruye Java/Node ni modifica automáticamente este ``CHANGELOG.md``. El despliegue manual llama a ``cd.yml`` para Java/Node y a ``cd-flutter.yml`` para Flutter.

Las APIs usan su workflow específico y seleccionan el entorno a partir de la rama: ``develop`` despliega a Desarrollo, ``release/*`` a Preproducción y ``main``/``hotfix/*`` a Producción.

### Spec-Driven Development (SDD)

La carpeta ``specs/`` es fundamental para la metodología SDD con agentes de IA:

1. Las especificaciones se definen antes del código
2. Los agentes de IA pueden usar estas specs para generar/validar código
3. Los cambios se controlan mediante las especificaciones técnicas
4. Facilita la trazabilidad entre requisitos y código

---

## 📝 Control de Versiones

### ``CHANGELOG.md``

La release de GCICD lee la versión declarada para cada módulo y crea un tag con el formato ``<nombre-modulo>-v<versión>`` y una GitHub Release con el changelog de ese módulo. No actualiza automáticamente el ``CHANGELOG.md`` de este repositorio.

**Ejemplo** del tag y título de una release:

```markdown
Tag: `users-api-v2.1.0`
Título: `users-api v2.1.0`
```

### git-cliff

El archivo ``cliff.toml`` configura [git-cliff](https://git-cliff.org) y documenta el formato de commits [Conventional Commits](https://www.conventionalcommits.org). GCICD lo invoca con el path del módulo y su patrón de tags; el patrón de este archivo debe mantenerse alineado si se usa git-cliff localmente.

Formatos de commits esperados:

| Formato | Descripción |
|---|---|
| `feat(scope): descripción` | Nueva funcionalidad |
| `fix(scope): descripción` | Corrección de bug |
| `docs: descripción` | Cambios en documentación |
| `refactor: descripción` | Refactorización de código |
| `feat!: descripción` | Cambio con breaking changes |

Cada prefijo se agrupa en una sección distinta del CHANGELOG: ``feat`` → *Features*, ``fix`` → *Bug Fixes*, ``perf`` → *Performance*, commits/bodies relacionados con seguridad → *Security*, ``refactor`` → *Refactoring*, ``test`` → *Testing*, ``docs`` → *Documentation*, ``ci`` → *CI/CD*, y los cambios incompatibles (``feat!``, ``BREAKING CHANGE``) siempre encabezan la versión en *Breaking Changes*.

> 📌 **Puntos a revisar** antes de usar la plantilla en un proyecto real:
>
> - **``tag_pattern``** — GCICD crea tags ``<módulo>-v<versión>``. El patrón actual de ``cliff.toml`` todavía sigue el formato antiguo y debe actualizarse para generar changelogs localmente con los nuevos tags.
> - **``[remote.github]``** — ``owner`` y ``repo`` vienen como placeholders (``MY_ORG/my-repo``) y deben actualizarse con la organización/repositorio reales para que los enlaces a commits y comparaciones del CHANGELOG funcionen.

El workflow de release se ejecuta al hacer push a ``main``; genera GitHub Releases por módulo afectado. El ``CHANGELOG.md`` local no se modifica con ese flujo.

---

## 🌿 Flujo de Trabajo GitFlow

Este repositorio sigue un flujo GitFlow completo:

### Ramas Principales

- **``main``** — Rama de producción, código estable y desplegable
- **``develop``** — Rama de desarrollo, integración continua

### Ramas de Soporte

- **``feature/*``** — Nuevas funcionalidades (se crean desde ``develop``)
- **``release/*``** — Preparación de nuevas versiones (desde ``develop``)
- **``hotfix/*``** — Correcciones urgentes en producción (desde ``main``)

### Proceso de Merge a Main

Para mergear a `main` desde `release/*` o `hotfix/*`:

1. Crear un Pull Request utilizando la plantilla proporcionada
2. Completar todos los campos de la plantilla
3. Asegurar que todos los workflows de CI/CD han pasado correctamente
4. Solicitar revisión del equipo
5. Una vez aprobado, realizar el merge

La plantilla de PR se aplicará automáticamente al crear PRs hacia ``main``.

---

## 🚀 Guía de Uso

### 1. Clonar la Plantilla

```bash
git clone <url-del-repo>
cd <nombre-del-repo>
```

### 2. Personalizar Módulos
1. Edita ``modules.json`` según tus necesidades
2. Da de alta cada módulo construible en ``.github/CMDB.yaml`` con su ruta, ``tech`` (``java``, ``node`` o ``flutter``) y ``version``
3. Elimina las carpetas de módulos que no necesites
4. Renombra los módulos según tu proyecto
5. Actualiza la documentación en ``docs/`` y ``specs/``

### 3. Configurar CODEOWNERS

Edita ``.github/CODEOWNERS`` para definir los responsables de cada módulo, además de las reglas ya incluidas para ``.github/`` e ``infraestructura/``:

```text
/construccion/back/users-api/  @backend-team
/construccion/front/web/       @frontend-team
/specs/                        @architects @tech-leads
```

### 4. Configurar git-cliff

Actualiza ``cliff.toml`` con los datos reales del repositorio:
1. Rellena ``remote.github.owner`` y ``remote.github.repo``
2. Alinea ``tag_pattern`` con ``<nombre-modulo>-v<versión>`` si vas a generar changelogs localmente

### 5. Desarrollar
1. Crea una rama ``feature/`` desde ``develop``
2. Desarrolla siguiendo las specs en ``specs/``
3. Haz commits siguiendo Conventional Commits
4. Crea un PR hacia ``develop``

### 6. Release
1. Crea una rama ``release/x.y.z`` desde ``develop``
2. Realiza últimas pruebas y ajustes
3. Crea un PR hacia ``main`` usando la plantilla proporcionada
4. Al llegar el merge a ``main``, el workflow creará tags y GitHub Releases para los módulos cambiados

---

## 📚 Recursos Adicionales

- [Conventional Commits](https://www.conventionalcommits.org)
- [GitFlow Workflow](https://www.atlassian.com/git/tutorials/comparing-workflows/gitflow-workflow)
- [git-cliff Documentation](https://git-cliff.org/docs)
- [Spec-Driven Development](https://aider.chat/docs/sdd.html)

---





