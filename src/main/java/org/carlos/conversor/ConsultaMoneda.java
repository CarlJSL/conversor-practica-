package org.carlos.conversor;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda {

    private static final String API_KEY = System.getenv("EXCHANGERATE_API_KEY");

    public double obtenerTasa(String monedaBase, String monedaDestino) {
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new RuntimeException("Falta la variable de entorno EXCHANGERATE_API_KEY.");
        }
        String direccion = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + monedaBase;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("Error HTTP: " + response.statusCode());
            }

            Gson gson = new Gson();
            MonedaRespuesta datos = gson.fromJson(response.body(), MonedaRespuesta.class);

            if (datos == null || datos.getConversion_rates() == null) {
                throw new RuntimeException("No se pudieron leer las tasas de conversión.");
            }

            Double tasa = datos.getConversion_rates().get(monedaDestino);

            if (tasa == null) {
                throw new RuntimeException("No se encontró la moneda destino: " + monedaDestino);
            }

            return tasa;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Consulta interrumpida: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException("No fue posible consultar la API: " + e.getMessage());
        }
    }
}