package com.example.exam.service;


import com.example.exam.dto.AnimalResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface AnimalSevice {

    AnimalResponseDto.GetAnimalResponseDto getPet(Integer id);

    AnimalResponseDto.PostAnimalResponseDto postAnimal(AnimalResponseDto.PostAnimalRequestDto animalRequestDto);

}
