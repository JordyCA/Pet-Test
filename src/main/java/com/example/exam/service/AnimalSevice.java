package com.example.exam.service;


import com.example.exam.dto.AnimalResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface AnimalSevice {

    AnimalResponseDto.GetAnimalResponseDto getPet(Integer id);

}
