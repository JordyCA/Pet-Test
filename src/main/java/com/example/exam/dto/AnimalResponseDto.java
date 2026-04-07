package com.example.exam.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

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

    @Getter
    @Setter
    public static class PostAnimalRequestDto {
        private Integer id;
        private String status;
        private String name;
    }

    @Getter
    @Setter
    @Builder
    public static class PostAnimalResponseDto {
        private String transactionId;
        private Date dateCreated;
        private Boolean status;
        private String name;
    }

}
