package com.vda.pet_manager.repository;

import com.vda.pet_manager.model.Pet;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;


@Component
public class PetRepository {

    public static ConcurrentMap<Long, Pet> PETS = new ConcurrentHashMap<>();
    public static AtomicLong RELEVANT_ID = new AtomicLong(0);

    public Pet createPet(Pet pet){
        Pet newPet = new Pet(RELEVANT_ID.incrementAndGet(), pet.getName(), pet.getUserId());
        PETS.put(newPet.getId(), newPet);
        return newPet;
    }

    public void deleteAllPetsByUserId(Long userId){
        PETS.values().removeIf(pet -> Objects.equals(pet.getUserId(), userId));
    }

    public List<Pet> findAll(){
        return PETS.values().stream().toList();
    }

    public Pet findPetById(Long id){
        existsById(id);
        return PETS.get(id);
    }

    public void existsById(Long id){
        boolean isExists = PETS.containsKey(id);
        if (!isExists){
            throw new NoSuchElementException("Id does not exist in Pet");
        }
    }

    public Pet updatePet(Long id, Pet pet){
        Pet updatedPet = findPetById(id);
        updatedPet.setName(pet.getName());
        return updatedPet;
    }

    public void deletePet(Long id){
        PETS.remove(id);
    }

}
