# Toolchain de todos os targets ativos. Versões fixas; mudou aqui, mude também check-toolchain.sh.
FROM mcr.microsoft.com/devcontainers/base:1.2.4-ubuntu-24.04

ARG DOTNET_8=8.0.404
ARG DOTNET_10=10.0.100
ARG TEMURIN=21
ARG MAVEN=3.9.9
ARG NODE=22.11.0
ARG ANGULAR_CLI=20.3.0
ARG LIQUIBASE=4.29.2
ARG KUBECTL=1.31.3
ARG KUSTOMIZE=5.8.3
ARG UV=0.5.4

RUN apt-get update && apt-get install -y --no-install-recommends \
      make postgresql-client openjdk-${TEMURIN}-jdk-headless unzip ca-certificates curl \
    && rm -rf /var/lib/apt/lists/*

# .NET 8 e 10 lado a lado (cada target declara o TFM; global.json fixa o SDK do repo).
RUN curl -fsSL https://dot.net/v1/dotnet-install.sh -o /tmp/dotnet-install.sh \
    && bash /tmp/dotnet-install.sh --version ${DOTNET_8} --install-dir /usr/share/dotnet \
    && bash /tmp/dotnet-install.sh --version ${DOTNET_10} --install-dir /usr/share/dotnet \
    && ln -s /usr/share/dotnet/dotnet /usr/local/bin/dotnet && rm /tmp/dotnet-install.sh

RUN curl -fsSL https://archive.apache.org/dist/maven/maven-3/${MAVEN}/binaries/apache-maven-${MAVEN}-bin.tar.gz \
      | tar -xz -C /opt && ln -s /opt/apache-maven-${MAVEN}/bin/mvn /usr/local/bin/mvn

RUN curl -fsSL https://nodejs.org/dist/v${NODE}/node-v${NODE}-linux-x64.tar.xz \
      | tar -xJ -C /opt && ln -s /opt/node-v${NODE}-linux-x64/bin/* /usr/local/bin/ \
    && npm install -g @angular/cli@${ANGULAR_CLI} && ln -sf /opt/node-v${NODE}-linux-x64/bin/ng /usr/local/bin/ng

RUN curl -fsSL https://github.com/liquibase/liquibase/releases/download/v${LIQUIBASE}/liquibase-${LIQUIBASE}.tar.gz \
      | (mkdir -p /opt/liquibase && tar -xz -C /opt/liquibase) && ln -s /opt/liquibase/liquibase /usr/local/bin/liquibase

RUN curl -fsSL https://dl.k8s.io/release/v${KUBECTL}/bin/linux/amd64/kubectl -o /usr/local/bin/kubectl \
    && chmod +x /usr/local/bin/kubectl \
    && curl -fsSL https://github.com/kubernetes-sigs/kustomize/releases/download/kustomize%2Fv${KUSTOMIZE}/kustomize_v${KUSTOMIZE}_linux_amd64.tar.gz \
      | tar -xz -C /usr/local/bin

# CLI do Hermes (make test/plan/doctor) via uv.
RUN curl -fsSL https://github.com/astral-sh/uv/releases/download/${UV}/uv-x86_64-unknown-linux-gnu.tar.gz \
      | tar -xz -C /usr/local/bin --strip-components=1
