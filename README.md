# Conversor de Monedas

Aplicación de consola en Java que convierte monedas en tiempo real usando la API de ExchangeRate-API.

## Pares soportados

USD ↔ MXN · EUR ↔ MXN · USD ↔ EUR

## Cómo ejecutar

1. Define la variable de entorno `EXCHANGERATE_API_KEY` con tu API key:

   **PowerShell (sesión actual):**
   ```powershell
   $env:EXCHANGERATE_API_KEY = "tu_api_key"
   ```

   **Windows (permanente):**
   ```powershell
   [System.Environment]::SetEnvironmentVariable("EXCHANGERATE_API_KEY", "tu_api_key", "User")
   ```

   **IntelliJ IDEA:** `Run > Edit Configurations... > Environment variables`

2. Compila con Maven: `mvn package`
3. Ejecuta `Principal.java`

## Stack

Java 22 · Maven · Gson · ExchangeRate-API

## Autor

Carlos Sipan