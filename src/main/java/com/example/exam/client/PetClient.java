package com.example.exam.client;

import com.example.exam.config.PetApiConfig;
import com.example.exam.domain.model.PetModel;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@AllArgsConstructor
public class PetClient {

    private final RestTemplate restTemplate;
    private final PetApiConfig petApiConfig;

    public ResponseEntity<String> getPet(
            Integer idPet
    ) {
        ResponseEntity<String> response = restTemplate
                .getForEntity(petApiConfig.getPet() + "/pet/" + idPet, String.class);
        return response;
    }

    public ResponseEntity<String> postPet(
            PetModel.PostPetModel postPetRequestModel
    ) {
        ResponseEntity<String> response = restTemplate
                .postForEntity(petApiConfig.getPet() + "/pet", postPetRequestModel, String.class);
        return response;
    }
}
