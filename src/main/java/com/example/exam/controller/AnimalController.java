package com.example.exam.controller;


import com.example.exam.dto.AnimalResponseDto;
import com.example.exam.service.AnimalSevice;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AnimalController {

    private final AnimalSevice animalSevice;

    @PostMapping("/pet")
    public ResponseEntity<AnimalResponseDto.PostAnimalResponseDto> postAnimal(
            @RequestBody AnimalResponseDto.PostAnimalRequestDto postAnimalRequest
    ) {
        AnimalResponseDto.PostAnimalResponseDto responseDto = animalSevice.postAnimal(postAnimalRequest);

        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/pet/{idPet}")
    public ResponseEntity<AnimalResponseDto.GetAnimalResponseDto> getAnimal(
            @PathVariable(required = true, name = "idPet") Integer petId
    ) {
        AnimalResponseDto.GetAnimalResponseDto getAnimalDto = animalSevice.getPet(petId);
        return ResponseEntity.ok(getAnimalDto);
    }


}
