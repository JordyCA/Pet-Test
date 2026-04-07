package com.example.exam.service;


import com.example.exam.client.PetClient;
import com.google.gson.Gson;

import com.example.exam.domain.model.PetModel;
import com.example.exam.dto.AnimalResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.lang.reflect.Array;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AnimalSeviceImpl implements AnimalSevice {

    private final PetClient petClient;

    @Override
    public AnimalResponseDto.GetAnimalResponseDto getPet(Integer id) {

        ResponseEntity<String> response = petClient.getPet(id);

        PetModel.GetPetModel pet = new Gson().fromJson(response.getBody().replace("_", ""),
                PetModel.GetPetModel.class);

        AnimalResponseDto.GetAnimalResponseDto responseAnimal = AnimalResponseDto
                .GetAnimalResponseDto
                .builder()
                .id(pet.getId())
                .name(pet.getName())
                .status(pet.getStatus())
                .build();

        return responseAnimal;
    }

    @Override
    public AnimalResponseDto.PostAnimalResponseDto postAnimal(AnimalResponseDto.PostAnimalRequestDto animalRequestDto) {

        PetModel.PostPetModel postPetRequestModel = PetModel
                .PostPetModel
                .builder()
                .id(animalRequestDto.getId())
                .name(animalRequestDto.getName())
                .status(animalRequestDto.getStatus())
                .photUrls(new String[]{"guides-labrador"})
                .category(
                        PetModel.Category.builder()
                                .id(1)
                                .name("Animal")
                                .build()
                )
                .tags(
                        List.of(
                                PetModel.Tags.builder()
                                        .id(1)
                                        .name("Animal")
                                        .build()
                        )
                )
                .build();

        ResponseEntity<String> response = petClient.postPet(postPetRequestModel);
        System.out.println(response.getBody());

        PetModel.PostPetModel pet = new Gson().fromJson(response.getBody().replace("_", ""),
                PetModel.PostPetModel.class);

        AnimalResponseDto.PostAnimalResponseDto responseDto = AnimalResponseDto.PostAnimalResponseDto
                .builder().build();

        if (!Objects.isNull(pet)) {
            responseDto.setTransactionId(UUID.randomUUID().toString());
            responseDto.setStatus(Boolean.TRUE);
            responseDto.setDateCreated(new Date());
            responseDto.setName(pet.getName());
        }

        return responseDto;
    }
}
