package com.vda.pet_manager;

import com.vda.pet_manager.dto.PetDto;
import com.vda.pet_manager.model.Pet;
import com.vda.pet_manager.model.User;
import com.vda.pet_manager.service.PetService;
import com.vda.pet_manager.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
public class PetControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    PetService petService;

    @Autowired
    UserService userService;

    private long userId;

    @BeforeEach
    public void createUser() {
        User user = userService.createUser(
                new User(1, "Kate", "test@mail.com", 20));
        userId = user.getId();
    }

    @Test
    public void shouldCreatePet() throws Exception {
        String name = "Rex";

        PetDto pet = new PetDto(name, userId);

        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pet)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.userId").value(userId));
    }

    @Test
    public void shouldReturnAllPets() throws Exception {
        Pet pet = petService.createPet(new Pet("Rex", userId));

        mockMvc.perform(get("/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(pet.getName()))
                .andExpect(jsonPath("$[0].userId").value(pet.getUserId()));
    }

    @Test
    public void shouldUpdatePet() throws Exception {
        Pet pet = petService.createPet(new Pet("Rex", userId));

        String updatedName = "Max";

        PetDto updatedPet = new PetDto(updatedName, userId);

        mockMvc.perform(put("/pets/" + pet.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedPet)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(updatedName));
    }

    @Test
    public void shouldDeletePet() throws Exception {
        Pet pet = petService.createPet(new Pet("Rex", userId));

        mockMvc.perform(delete("/pets/" + pet.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.id == " + pet.getId() + ")]").isEmpty());
    }
}