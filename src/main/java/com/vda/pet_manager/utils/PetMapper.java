package com.vda.pet_manager.utils;

import com.vda.pet_manager.dto.PetDto;
import com.vda.pet_manager.model.Pet;

public class PetMapper {

    public static Pet toDomain(PetDto petRequest){
        return new Pet(petRequest.name(), petRequest.userId());
    }

    public static PetDto toResponse(Pet pet){
        return new PetDto(pet.getId(), pet.getName(), pet.getUserId());
    }

}
