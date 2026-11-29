# Contexto = raiz do repo (convenção do Hermes).
FROM mcr.microsoft.com/dotnet/sdk:8.0 AS build
WORKDIR /src
COPY global.json ./
COPY shared/libraries/loja-core/ shared/libraries/loja-core/
COPY apps/backend/loja-api/ apps/backend/loja-api/
RUN dotnet publish apps/backend/loja-api/src/Loja.LojaApi.Api/Loja.LojaApi.Api.csproj -c Release -o /out

FROM mcr.microsoft.com/dotnet/aspnet:8.0
WORKDIR /app
COPY --from=build /out .
USER $APP_UID
EXPOSE 8080
ENTRYPOINT ["dotnet", "Loja.LojaApi.Api.dll"]
