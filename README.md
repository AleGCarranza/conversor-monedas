# Conversor de Monedas

Aplicación Java que permite convertir entre diferentes monedas utilizando tasas de cambio en tiempo real.

## Características

- Conversión entre múltiples monedas
- Tasas de cambio actualizadas en tiempo real
- Interfaz de consola interactiva
- Conversiones predefinidas (USD, ARS, BRL, COP)
- Opción de conversión personalizada

## Requisitos

- Java 11 o superior
- Maven
- Conexión a Internet

## Configuración

1. Obtén una API key gratuita en [ExchangeRate-API](https://www.exchangerate-api.com/)
2. Reemplaza `YOUR_API_KEY` en `src/ApiClient.java` con tu clave

## Compilación y Ejecución

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar
mvn exec:java -Dexec.mainClass="Main"
```

## Uso

Selecciona una opción del menú:
1. Conversiones rápidas entre monedas populares
2. Conversión personalizada para cualquier par de monedas
3. Ingresa la cantidad a convertir
4. Obtén el resultado con la tasa de cambio aplicada

## Estructura del Proyecto

- `Main.java` - Punto de entrada y menú interactivo
- `ConversorMonedas.java` - Lógica de conversión
- `ApiClient.java` - Cliente HTTP para consumir la API
- `Conversion.java` - Modelo de datos para representar conversiones
