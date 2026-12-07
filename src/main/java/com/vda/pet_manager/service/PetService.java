package com.vda.pet_manager.service;

import com.vda.pet_manager.model.Pet;
import com.vda.pet_manager.model.User;
import com.vda.pet_manager.repository.PetRepository;
import com.vda.pet_manager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class PetService {

    private final UserRepository userRepository;
    private final PetRepository petRepository;

    public PetService(UserRepository userRepository, PetRepository petRepository, UserService userService){
        this.userRepository = userRepository;
        this.petRepository = petRepository;
    }

    public Pet createPet(Pet pet){
        Pet newPet = petRepository.createPet(pet);
        User user = userRepository.findUserById(pet.getUserId());
        user.getPets().add(newPet);
        return newPet;
    }

    public Pet updatePet(Long id, Pet currentPet){
        return petRepository.updatePet(id, currentPet);
    }

    public List<Pet> findAll(){
        return petRepository.findAll();
    }

    public Pet findPetById(Long id){
        return petRepository.findPetById(id);
    }

    public void deletePet(Long id){
        Pet currentPet = findPetById(id);
        User user = userRepository.findUserById(currentPet.getUserId());
        petRepository.deletePet(id);
        user.getPets().removeIf(pet -> Objects.equals(pet.getId(), id));
    }



}
