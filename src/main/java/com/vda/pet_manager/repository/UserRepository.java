package com.vda.pet_manager.repository;

import com.vda.pet_manager.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class UserRepository {

    public static ConcurrentMap<Long, User> USERS = new ConcurrentHashMap<>();
    public static AtomicLong RELEVANT_ID = new AtomicLong(0);

    public User createUser(User user){
        User newUser = new User(
                RELEVANT_ID.incrementAndGet(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                new ArrayList<>());
        USERS.put(newUser.getId(), newUser);
        return newUser;
    }

    public User findUserById(Long id){
        existsById(id);
        return USERS.get(id);
    }

    public void deleteUser(Long id){
        USERS.remove(id);
    }

    public User updateUser(Long id, User user){
        User updatedUser = findUserById(id);
        updatedUser.setName(user.getName());
        updatedUser.setEmail(user.getEmail());
        updatedUser.setAge(user.getAge());

        return updatedUser;
    }

    public void existsById(Long id){
        boolean isExists = USERS.containsKey(id);
        if (!isExists){
            throw new NoSuchElementException("Id does not exist in User");
        }
    }

    public int count(){
        return USERS.size();
    }

    public List<User> findAll() {
        return USERS.values().stream().toList();
    }
}
