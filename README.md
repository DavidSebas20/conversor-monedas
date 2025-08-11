# Conversor de Monedas

Este es un programa en Java que permite realizar conversiones entre distintas monedas utilizando la API de [ExchangeRate-API](https://www.exchangerate-api.com/).  
El programa ofrece un menú interactivo por consola, historial de conversiones con marcas de tiempo y soporte para múltiples monedas.

## Características

- Conversión entre diferentes pares de monedas.
- Soporte para más monedas, incluyendo USD, ARS, BRL, COP y EUR.
- Historial de conversiones consultable durante la ejecución.
- Registros con fecha y hora exacta utilizando `java.time.LocalDateTime`.
- Exportación del historial de conversiones a un archivo `historial.json` al salir del programa.

## Requisitos

- **Java 21** o superior.
- **Maven** configurado en el proyecto.
- Dependencia de Gson para manejo de JSON.

## Instalación

1. Clonar o descargar este repositorio.
2. Abrir el proyecto en IntelliJ IDEA (u otro IDE compatible con Maven).
3. Asegurarse de tener la dependencia de Gson en el archivo `pom.xml`:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

4. Compilar y ejecutar el proyecto.

## Uso

Al iniciar el programa, se mostrará un menú con opciones como:

```
1) Dólar >> Peso argentino
2) Peso argentino >> Dólar
3) Dólar >> Real brasileño
4) Real brasileño >> Dólar
5) Dólar >> Peso colombiano
6) Peso colombiano >> Dólar
7) Euro >> Dólar
8) Dólar >> Euro
9) Ver historial
10) Salir
```

- Seleccionar la opción deseada.
- Ingresar el monto a convertir.
- El resultado se mostrará en pantalla.
- Se puede consultar el historial en cualquier momento con la opción 9.
- Al salir, el historial se guardará en un archivo `historial.json` en el directorio del proyecto.

## Archivo de historial

El archivo `historial.json` contendrá un listado con todas las conversiones realizadas en la sesión, incluyendo:

- Fecha y hora de la conversión.
- Moneda de origen.
- Moneda de destino.
- Monto original.
- Monto convertido.

Ejemplo:

```json
[
  {
    "fecha": "2025-08-10 21:35:12",
    "moneda_origen": "USD",
    "moneda_destino": "ARS",
    "monto_origen": "100.00",
    "monto_convertido": "132942.00"
  }
]
```
