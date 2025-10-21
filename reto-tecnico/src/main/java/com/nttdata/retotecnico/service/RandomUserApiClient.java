package com.nttdata.retotecnico.service;

import com.nttdata.retotecnico.model.RandomUserResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RandomUserApiClient {
    private static final String RANDOMUSER_API_URL = "https://randomuser.me/api/?results=10";
    private final RestTemplate restTemplate = new RestTemplate();
    public RandomUserResponse obtenerUsuariosAleatorios() {
        return restTemplate.getForObject(RANDOMUSER_API_URL, RandomUserResponse.class);
    }
}
