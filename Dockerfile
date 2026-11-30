# syntax=docker/dockerfile:1

# Imagen oficial de Eclipse Che / Devfile Universal Developer Image.
# Sobrescribible durante el build mediante --build-arg UDI_BASE_IMAGE=...
ARG UDI_BASE_IMAGE=quay.io/devfile/universal-developer-image:ubi10-latest

FROM ${UDI_BASE_IMAGE}

# La UDI UBI9 ya incluye:
# - Java 8, 11, 17 y 21 (Java 17 predeterminado en la versión documentada)
# - Node.js 18, 20 y 22 (Node 22 predeterminado)
# - Python 3.11
# - Maven y Gradle mediante SDKMAN
# - Git, npm, Yarn y herramientas habituales
#
# No se sobrescribe ENTRYPOINT/CMD para conservar la inicialización de la UDI
# (incluido el soporte kubedock).
#
# Si los workspaces no tienen salida a Internet, configura los gestores de
# paquetes para utilizar repositorios internos (Nexus, Artifactory,
# Azure Artifacts, etc.). Esta imagen contiene los runtimes, no las
# dependencias específicas de cada proyecto.

LABEL org.opencontainers.image.title="Monorepo Eclipse Che Developer Image"
LABEL org.opencontainers.image.description="Eclipse Che Universal Developer Image UBI10 para el monorepo"
LABEL org.opencontainers.image.vendor="Development Platform"
