
.DEFAULT_GOAL := help
SHELL := /bin/bash

# Rutas por defecto de los módulos
FRONT_MODULE ?= construccion/front
BACK_MODULE ?= construccion/back
BATCH_MODULE ?= construccion/batch

# Comando para ejecutar un batch concreto
COMMAND ?=

.PHONY: help install frontend backend batch

help: ## Muestra los comandos disponibles
	@echo ""
	@echo "Monorepo development commands"
	@echo "-----------------------------"
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | \
		awk 'BEGIN {FS = ":.*?## "}; {printf "  %-15s %s\n", $$1, $$2}'
	@echo ""
	@echo "Ejemplos:"
	@echo "  make frontend FRONT_MODULE=construccion/front/web"
	@echo "  make backend BACK_MODULE=construccion/back/api"
	@echo "  make batch BATCH_MODULE=construccion/batch/importer COMMAND='python main.py'"
	@echo ""

install: ## Instala las dependencias de todos los módulos
	@echo "Instalando dependencias del monorepo..."
	@set -e; \
	while IFS= read -r -d '' file; do \
		dir=$$(dirname "$$file"); \
		echo ""; \
		echo "Instalando dependencias Node.js: $$dir"; \
		cd "$$dir"; \
		if [ -f pnpm-lock.yaml ]; then \
			pnpm install --frozen-lockfile; \
		elif [ -f yarn.lock ]; then \
			yarn install --frozen-lockfile; \
		elif [ -f package-lock.json ]; then \
			npm ci; \
		else \
			npm install; \
		fi; \
		cd - >/dev/null; \
	done < <(find . -type d \( -name node_modules -o -name .git -o -name .venv \) -prune -o -type f -name package.json -print0); \
	while IFS= read -r -d '' file; do \
		dir=$$(dirname "$$file"); \
		echo ""; \
		echo "Resolviendo dependencias Maven: $$dir"; \
		cd "$$dir"; \
		if [ -f ./mvnw ]; then \
			chmod +x ./mvnw; \
			./mvnw dependency:go-offline; \
		else \
			mvn dependency:go-offline; \
		fi; \
		cd - >/dev/null; \
	done < <(find . -type d \( -name .git -o -name target -o -name node_modules \) -prune -o -type f -name pom.xml -print0); \
	while IFS= read -r -d '' file; do \
		dir=$$(dirname "$$file"); \
		echo ""; \
		echo "Resolviendo dependencias Gradle: $$dir"; \
		cd "$$dir"; \
		if [ -f ./gradlew ]; then \
			chmod +x ./gradlew; \
			./gradlew dependencies; \
		else \
			gradle dependencies; \
		fi; \
		cd - >/dev/null; \
	done < <(find . -type d \( -name .git -o -name build -o -name node_modules \) -prune -o -type f -name gradlew -print0); \
	while IFS= read -r -d '' file; do \
		dir=$$(dirname "$$file"); \
		echo ""; \
		echo "Instalando dependencias Python: $$dir"; \
		cd "$$dir"; \
		python3 -m venv .venv; \
		.venv/bin/python -m pip install --upgrade pip; \
		.venv/bin/pip install -r requirements.txt; \
		cd - >/dev/null; \
	done < <(find . -type d \( -name .git -o -name .venv -o -name node_modules \) -prune -o -type f -name requirements.txt -print0); \
	echo ""; \
	echo "Dependencias instaladas correctamente."

frontend: ## Ejecuta el frontend
	@set -e; \
	DIR="$(FRONT_MODULE)"; \
	if [ ! -f "$$DIR/package.json" ]; then \
		echo "ERROR: No se encuentra $$DIR/package.json"; \
		exit 1; \
	fi; \
	echo "Iniciando frontend: $$DIR"; \
	cd "$$DIR"; \
	if [ -f pnpm-lock.yaml ]; then \
		RUN="pnpm"; \
	elif [ -f yarn.lock ]; then \
		RUN="yarn"; \
	else \
		RUN="npm"; \
	fi; \
	if node -e "process.exit(require('./package.json').scripts?.dev ? 0 : 1)"; then \
		$$RUN run dev -- --host 0.0.0.0; \
	elif node -e "process.exit(require('./package.json').scripts?.start ? 0 : 1)"; then \
		$$RUN run start -- --host 0.0.0.0; \
	else \
		echo "ERROR: No se encuentra un script dev o start en package.json"; \
		exit 1; \
	fi

backend: ## Ejecuta el backend
	@set -e; \
	DIR="$(BACK_MODULE)"; \
	if [ ! -d "$$DIR" ]; then \
		echo "ERROR: No existe el directorio $$DIR"; \
		exit 1; \
	fi; \
	echo "Iniciando backend: $$DIR"; \
	cd "$$DIR"; \
	if [ -f pom.xml ]; then \
		if [ -f ./mvnw ]; then \
			chmod +x ./mvnw; \
			./mvnw spring-boot:run; \
		else \
			mvn spring-boot:run; \
		fi; \
	elif [ -f gradlew ]; then \
		chmod +x ./gradlew; \
		./gradlew bootRun; \
	elif [ -f package.json ]; then \
		if [ -f pnpm-lock.yaml ]; then \
			RUN="pnpm"; \
		elif [ -f yarn.lock ]; then \
			RUN="yarn"; \
		else \
			RUN="npm"; \
		fi; \
		if node -e "process.exit(require('./package.json').scripts?.['start:dev'] ? 0 : 1)"; then \
			$$RUN run start:dev; \
		elif node -e "process.exit(require('./package.json').scripts?.start ? 0 : 1)"; then \
			$$RUN run start; \
		else \
			echo "ERROR: No se encuentra un script start:dev o start"; \
			exit 1; \
		fi; \
	else \
		echo "ERROR: No se reconoce la tecnología del backend"; \
		exit 1; \
	fi

batch: ## Ejecuta un batch indicando su comando
	@if [ ! -d "$(BATCH_MODULE)" ]; then \
		echo "ERROR: No existe el directorio $(BATCH_MODULE)"; \
		exit 1; \
	fi
	@if [ -z "$(COMMAND)" ]; then \
		echo "ERROR: Debes indicar el comando que quieres ejecutar."; \
		echo "Ejemplo: make batch COMMAND='python main.py'"; \
		exit 1; \
	fi
	@echo "Ejecutando batch: $(BATCH_MODULE)"
	@cd "$(BATCH_MODULE)" && bash -lc "$(COMMAND)"

