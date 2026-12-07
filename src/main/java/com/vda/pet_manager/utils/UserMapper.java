package com.vda.pet_manager.utils;

import com.vda.pet_manager.dto.UserDto;
import com.vda.pet_manager.model.User;

public class UserMapper {

    public static User toDomain(UserDto userRequest){
        return new User(userRequest.name(), userRequest.email(), userRequest.age());
    }

    public static UserDto toResponse(User user){
        return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getAge(), user.getPets());
    }

}
