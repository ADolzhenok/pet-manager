package com.vda.pet_manager.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PetDto(
        @JsonProperty(access = JsonProperty.Access.READ_ONLY)
        Long id,

        @NotBlank(message = "Name cannot be blank")
        String name,

        @Min(value = 1, message = "userId must be positive")
        Long userId
) {

        public PetDto(String name, long userId){
                this(null, name, userId);
        }

}
