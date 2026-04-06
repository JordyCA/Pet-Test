package com.example.exam.service;


import com.google.gson.Gson;

import com.example.exam.domain.model.Pet;
import com.example.exam.dto.AnimalResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AnimalSeviceImpl implements AnimalSevice {

    @Override
    public AnimalResponseDto.GetAnimalResponseDto getPet(Integer id) {
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response = restTemplate.getForEntity("https://petstore.swagger.io/v2/pet/" + id, String.class);
        System.out.println(response.getBody());

        AnimalResponseDto.GetAnimalResponseDto responseAnimal = AnimalResponseDto.GetAnimalResponseDto.builder().build();
        try {

            Pet pet = new Gson().fromJson(response.getBody().replace("_", ""),
                    Pet.class);

         System.out.println(pet.toString());
//


            AnimalResponseDto.GetAnimalResponseDto responseDto = AnimalResponseDto.GetAnimalResponseDto.builder()
                .id(pet.getId())
                .name(pet.getName())
                .status(pet.getStatus())
                .build();

    } catch (Exception e) {
//            System.out.println(e.getMessage());
     }
        return responseAnimal;
    }
}
