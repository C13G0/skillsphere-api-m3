package com.grupo10.skillsphere.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * Cliente HTTP para consumir la API REST de Supabase.
 * Construye las cabeceras necesarias y genera las URLs para las tablas.
 */
@Component
public class SupabaseClient {

    private final RestTemplate restTemplate;
    private final String supabaseUrl;
    private final String supabaseKey;

    public SupabaseClient(RestTemplate restTemplate, @Value("${supabase.url}") String supabaseUrl, @Value("${supabase.key}") String supabaseKey) {
        this.restTemplate = restTemplate;
        this.supabaseUrl = supabaseUrl != null ? supabaseUrl : "https://ubafnnnjgedgueilqihx.supabase.co";
        this.supabaseKey = supabaseKey != null ? supabaseKey : "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InViYWZubm5qZ2VkZ3VlaWxxaWh4Iiwicm9sZSI6InNlcnZpY2Vfcm9sZSIsImlhdCI6MTc3NzcxODg1NywiZXhwIjoyMDkzMjk0ODU3fQ.EsmCy5tTch_bkP_S8_c02hjVQx4xDSzSZME3Gc2bnjs";
        System.out.println("Supabase URL: " + this.supabaseUrl);
        System.out.println("Supabase Key: " + (this.supabaseKey != null ? "set" : "null"));
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(MediaType.parseMediaTypes(MediaType.APPLICATION_JSON_VALUE));
        headers.set("apikey", supabaseKey);
        headers.set("Authorization", "Bearer " + supabaseKey);
        return headers;
    }

    private URI buildUri(String table, String query) {
        String base = supabaseUrl.endsWith("/") ? supabaseUrl.substring(0, supabaseUrl.length() - 1) : supabaseUrl;
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(base + "/rest/v1/" + table);
        if (query != null && !query.isEmpty()) {
            builder.query(query);
        }
        return builder.build().toUri();
    }

    public <T> T get(String table, String query, Class<T> responseType) {
        HttpEntity<Void> request = new HttpEntity<>(createHeaders());
        return restTemplate.exchange(buildUri(table, query), HttpMethod.GET, request, responseType).getBody();
    }

    public <T> T post(String table, Object body, Class<T> responseType) {
        HttpHeaders headers = createHeaders();
        headers.set("Prefer", "return=representation");
        HttpEntity<Object> request = new HttpEntity<>(body, headers);
        return restTemplate.exchange(buildUri(table, null), HttpMethod.POST, request, responseType).getBody();
    }

    public <T> T patch(String table, String query, Object body, Class<T> responseType) {
        HttpHeaders headers = createHeaders();
        headers.set("Prefer", "return=representation");
        HttpEntity<Object> request = new HttpEntity<>(body, headers);
        return restTemplate.exchange(buildUri(table, query), HttpMethod.PATCH, request, responseType).getBody();
    }

    public void delete(String table, String query) {
        HttpEntity<Void> request = new HttpEntity<>(createHeaders());
        restTemplate.exchange(buildUri(table, query), HttpMethod.DELETE, request, Void.class);
    }
}
