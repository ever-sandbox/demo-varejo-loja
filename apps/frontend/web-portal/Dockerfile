# Contexto = raiz do repo (convenção do Hermes).
FROM node:22.21.1-bookworm-slim AS build
WORKDIR /src
COPY apps/frontend/web-portal/package.json apps/frontend/web-portal/package-lock.json ./
RUN npm ci --no-audit --no-fund
COPY apps/frontend/web-portal/angular.json apps/frontend/web-portal/tsconfig.json apps/frontend/web-portal/tsconfig.app.json ./
COPY apps/frontend/web-portal/src src
RUN npm run build

FROM nginxinc/nginx-unprivileged:1.27.3-alpine
COPY apps/frontend/web-portal/docker/nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /src/dist/web-portal/browser /usr/share/nginx/html
EXPOSE 8080
