package org.example;

// Вывести только значение IP адреса с которого был сделан запрос
//(запрос выполняется по адресу “https://httpbin.org/ip”).

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class IpFetcher_number4 {
    private static final String IP_URL = "https://httpbin.org/ip";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String fetchPublicIp() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(IP_URL))
                .header("User-Agent", "JavaApp/1.0") // ← рекомендуется добавить
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("HTTP error: " + response.statusCode() + ", body: " + response.body());
        }


        JsonNode root = objectMapper.readTree(response.body());
        return root.get("origin").asText();
    }
}