package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import java.io.FileWriter;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class Main {
    private static final String API_KEY = "80e1e11763525598fe02b8a4";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    private static final List<Map<String, String>> historial = new ArrayList<>();
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = true;

        while (salir) {
            System.out.println("""
                    ***************************************************
                    Bienvenido/a al Conversor de Monedas =)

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
                    ***************************************************
                    """);
            System.out.print("Elija una opción: ");
            int opcion = sc.nextInt();
            double monto = 0.0;

            if (opcion >= 1 && opcion <= 8) {
                System.out.print("Ingrese el monto a convertir: ");
                monto = sc.nextDouble();
            }

            switch (opcion) {
                case 1 -> convertir("USD", "ARS", monto);
                case 2 -> convertir("ARS", "USD", monto);
                case 3 -> convertir("USD", "BRL", monto);
                case 4 -> convertir("BRL", "USD", monto);
                case 5 -> convertir("USD", "COP", monto);
                case 6 -> convertir("COP", "USD", monto);
                case 7 -> convertir("EUR", "USD", monto);
                case 8 -> convertir("USD", "EUR", monto);
                case 9 -> mostrarHistorial();
                case 10 -> {
                    guardarHistorialEnJson();
                    System.out.println("Saliendo...");
                    salir = false;
                }
                default -> System.out.println("Opción no válida");
            }
        }
    }

    private static void convertir(String moneda, String moneda_resultado, double monto) {
        try {
            URL url = new URL(BASE_URL + API_KEY + "/latest/" + moneda);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            Scanner sc = new Scanner(con.getInputStream());
            StringBuilder response = new StringBuilder();
            while (sc.hasNext()) response.append(sc.nextLine());
            sc.close();

            JsonObject json = new Gson().fromJson(response.toString(), JsonObject.class);
            double tasa = json.getAsJsonObject("conversion_rates").get(moneda_resultado).getAsDouble();
            double resultado = monto * tasa;

            System.out.printf("%.2f %s = %.2f %s%n", monto, moneda, resultado, moneda_resultado);

            Map<String, String> registro = new LinkedHashMap<>();
            registro.put("fecha", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            registro.put("moneda_origen", moneda);
            registro.put("moneda_destino", moneda_resultado);
            registro.put("monto_origen", String.format("%.2f", monto));
            registro.put("monto_convertido", String.format("%.2f", resultado));
            historial.add(registro);

        } catch (Exception e) {
            System.out.println("Error al obtener datos");
        }
    }

    private static void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("No hay conversiones registradas.");
        } else {
            System.out.println("Historial de Conversiones:");
            historial.forEach(System.out::println);
        }
    }

    private static void guardarHistorialEnJson() {
        try (FileWriter writer = new FileWriter("historial.json")) {
            gson.toJson(historial, writer);
            System.out.println("Historial guardado en historial.json");
        } catch (IOException e) {
            System.out.println("Error al guardar historial en JSON");
        }
    }
}