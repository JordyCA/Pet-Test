package com.example.exam.domain.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.Map;

@Data
@Setter
@Getter
@ToString
public class PetModel {

    @Data
    @Setter
    @Getter
    @ToString
    public static class GetPetModel {
        private Integer id;
        private String name;
        private String status;
    }

    @Data
    @Setter
    @Getter
    @Builder
    @ToString
    public static class PostPetModel {
        private Integer id;
        private Category category;
        private String name;
        private String[] photUrls;
        private List<Tags> tags;
        private String status;
    }

    @Setter
    @Getter
    @Builder
    public static class Category {
        private Integer id;
        private String name;
    }

    @Setter
    @Getter
    @Builder
    public static class Tags {
        private Integer id;
        private String name;
    }

    /*
    * {
  "id": 0,
  "category": {
    "id": 0,
    "name": "string"
  },
  "name": "doggie",
  "photoUrls": [
    "string"
  ],
  "tags": [
    {
      "id": 0,
      "name": "string"
    }
  ],
  "status": "available"
}
    * */

}
