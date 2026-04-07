package com.example.exam.service;


import com.example.exam.client.PetClient;
import com.google.gson.Gson;

import com.example.exam.domain.model.Pet;
import com.example.exam.dto.AnimalResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@AllArgsConstructor
public class AnimalSeviceImpl implements AnimalSevice {

    private final PetClient petClient;

    @Override
    public AnimalResponseDto.GetAnimalResponseDto getPet(Integer id) {

        ResponseEntity<String> response = petClient.getPet(id);

        Pet pet = new Gson().fromJson(response.getBody().replace("_", ""),
                Pet.class);

        AnimalResponseDto.GetAnimalResponseDto responseAnimal = AnimalResponseDto.GetAnimalResponseDto.builder()
                .id(pet.getId())
                .name(pet.getName())
                .status(pet.getStatus())
                .build();


        return responseAnimal;
    }
}
