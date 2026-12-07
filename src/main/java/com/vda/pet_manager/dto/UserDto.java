package com.vda.pet_manager.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vda.pet_manager.model.Pet;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record UserDto(
        @JsonProperty(access = JsonProperty.Access.READ_ONLY)
        Long id,

        @NotBlank(message = "Name cannot be blank")
        String name,

        @NotBlank(message = "Email cannot be blank")
        @Email
        String email,

        @Min(value = 16, message = "Age must be 16+")
        int age,

        @JsonProperty(access = JsonProperty.Access.READ_ONLY)
        List<Pet> pets
) {

        public UserDto(String name, String email, int age){
                this(null, name, email, age, null);
        }

}
