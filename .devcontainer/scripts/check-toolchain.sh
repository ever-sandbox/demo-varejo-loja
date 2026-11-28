#!/usr/bin/env bash
# Confere ferramentas e versões esperadas do Dev Container. Sai com erro se faltar algo.
set -u
fail=0
check() { # nome comando padrão-esperado
  local out; out=$($2 2>&1 | head -n 3) || true
  if grep -qE "$3" <<<"$out"; then echo "✓ $1"; else echo "✗ $1: esperado /$3/, obtido: ${out%%$'\n'*}"; fail=1; fi
}
check "dotnet sdk 8"  "dotnet --list-sdks"   "^8\.0\.404"
check "dotnet sdk 10" "dotnet --list-sdks"   "^10\.0\.100"
check "java 21"       "java -version"        "version \"21"
check "maven 3.9.9"   "mvn -v"               "Apache Maven 3\.9\.9"
check "node 22.21.1"  "node --version"       "^v22\.21\.1"
check "angular cli"   "ng version"           "20\.3\.0"
check "liquibase"     "liquibase --version"  "4\.29\.2"
check "psql"          "psql --version"       "psql"
check "kubectl"       "kubectl version --client" "v1\.31\.3"
check "kustomize"     "kustomize version"    "v5\.8\.3"
check "docker"        "docker version --format {{.Client.Version}}" "^[0-9]"
check "docker compose" "docker compose version" "Docker Compose"
check "make"          "make --version"       "GNU Make"
check "uv"            "uv --version"         "0\.5\.4"
exit $fail
