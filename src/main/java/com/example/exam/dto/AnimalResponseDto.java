package com.example.exam.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AnimalResponseDto {

    @Getter
    @Setter
    @Builder
    public static class GetAnimalResponseDto {
        private Integer id;
        private String status;
        private String name;
    }

}
