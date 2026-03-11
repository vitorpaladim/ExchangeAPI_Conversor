package com.conversor;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateService {

    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    private final String apiKey;
    private final HttpClient httpClient;
    private final Gson gson;

    public ExchangeRateService(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    /**
     * Obtém a taxa de câmbio entre duas moedas usando a ExchangeRate API.
     *
     * @param moedaOrigem  Código da moeda de origem (ex: "USD")
     * @param moedaDestino Código da moeda de destino (ex: "BRL")
     * @return Taxa de conversão
     * @throws IOException          em caso de erro de conexão
     * @throws InterruptedException em caso de interrupção da requisição
     */
    public double obterTaxa(String moedaOrigem, String moedaDestino)
            throws IOException, InterruptedException {

        String url = BASE_URL + apiKey + "/pair/" + moedaOrigem + "/" + moedaDestino;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro na API. Código HTTP: " + response.statusCode());
        }

        // Desserialização com GSON
        ExchangeRateResponse exchangeResponse = gson.fromJson(
                response.body(), ExchangeRateResponse.class);

        if (!"success".equalsIgnoreCase(exchangeResponse.getResult())) {
            throw new IOException("API retornou erro: " + exchangeResponse.getResult());
        }

        return exchangeResponse.getConversionRate();
    }
}
