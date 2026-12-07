package com.vda.pet_manager;

import com.vda.pet_manager.dto.UserDto;
import com.vda.pet_manager.model.User;
import com.vda.pet_manager.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    UserService userService;

    @Test
    public void shouldCreateUser() throws Exception {
        String name = "Kate";
        String email = "test@mail.com";
        int age = 20;
        UserDto user = new UserDto(name, email, age);
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.age").value(age));
    }

    @Test
    public void shouldReturnBadRequest() throws Exception {
        String name = "";
        String email = "test";
        int age = 5;
        UserDto user = new UserDto(name, email, age);
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void shouldReturnUserById() throws Exception {
        User user = userService.createUser(new User("Alysa", "alysa@mail.com", 30));
        mockMvc.perform(get("/users/" + user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(user.getName()))
                .andExpect(jsonPath("$.email").value(user.getEmail()))
                .andExpect(jsonPath("$.age").value(user.getAge()));
    }

    @Test
    public void shouldReturnNotFound() throws Exception {
        mockMvc.perform(get("/users/10"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void shouldUpdateUser() throws Exception {
        String name = "Kate";
        String email = "test@mail.com";
        int age = 20;

        User user = userService.createUser(new User(name, email, age));

        String updatedName = "Anna";
        String updatedEmail = "anna@mail.com";
        int updatedAge = 25;

        UserDto updatedUser = new UserDto(updatedName, updatedEmail, updatedAge);

        mockMvc.perform(put("/users/" + user.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(updatedName))
                .andExpect(jsonPath("$.email").value(updatedEmail))
                .andExpect(jsonPath("$.age").value(updatedAge));
    }

    @Test
    public void shouldDeleteUser() throws Exception {
        User user = userService.createUser(
                new User("Kate", "test@mail.com", 20));

        mockMvc.perform(delete("/users/" + user.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/users/" + user.getId()))
                .andExpect(status().isNotFound());
    }

}
