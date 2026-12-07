package com.vda.pet_manager.service;

import com.vda.pet_manager.model.User;
import com.vda.pet_manager.repository.PetRepository;
import com.vda.pet_manager.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PetRepository petRepository;

    public UserService(UserRepository userRepository, PetRepository petRepository) {
        this.userRepository = userRepository;
        this.petRepository = petRepository;
    }

    public User createUser(User user){
        return userRepository.createUser(user);
    }

    public User findUserById(Long id){
        return userRepository.findUserById(id);
    }

    public User updateUser(Long id, User user){
        return userRepository.updateUser(id, user);
    }

    public void deleteUser(Long id){
        User user = findUserById(id);
        userRepository.deleteUser(id);
        if (!user.getPets().isEmpty())
            petRepository.deleteAllPetsByUserId(id);
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

}
