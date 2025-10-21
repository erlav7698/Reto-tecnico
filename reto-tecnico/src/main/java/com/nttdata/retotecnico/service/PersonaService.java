package com.nttdata.retotecnico.service;

import com.nttdata.retotecnico.model.Persona;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PersonaService {

    private static final String RANDOM_USER_API = "https://randomuser.me/api/";
    private final RestTemplate restTemplate = new RestTemplate();

    public List<Persona> obtenerPersonas(int cantidad) {
        String url = UriComponentsBuilder.fromHttpUrl(RANDOM_USER_API)
                .queryParam("results", cantidad)
                .queryParam("nat", "us,gb,es,fr,br,mx,ar,cl,co,pe")
                .toUriString();

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        if (response == null || !response.containsKey("results")) {
            return List.of();
        }

        List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");
        List<Persona> personas = new ArrayList<>();

        for (Map<String, Object> result : results) {
            Map<String, Object> name = (Map<String, Object>) result.get("name");
            Map<String, Object> location = (Map<String, Object>) result.get("location");
            Map<String, Object> picture = (Map<String, Object>) result.get("picture");
            Map<String, Object> dob = (Map<String, Object>) result.get("dob");

            String nombre = name.get("first") + " " + name.get("last");

            Number ageNumber = (Number) dob.get("age");
            int edad = ageNumber != null ? ageNumber.intValue() : 0;

            String pais = (String) location.get("country");
            String email = (String) result.get("email");
            String foto = (String) picture.get("large");

            personas.add(new Persona(nombre, edad, pais, email, foto));
        }

        return personas;
    }
}
