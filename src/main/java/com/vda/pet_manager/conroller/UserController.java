package com.vda.pet_manager.conroller;

import com.vda.pet_manager.dto.UserDto;
import com.vda.pet_manager.model.User;
import com.vda.pet_manager.service.UserService;
import com.vda.pet_manager.utils.UserMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto request){
        User createdUser = userService.createUser(UserMapper.toDomain(request));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UserMapper.toResponse(createdUser));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> findUserById(@PathVariable @Positive long id){
        User user = userService.findUserById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(UserMapper.toResponse(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(
            @PathVariable @Positive long id,
            @RequestBody @Valid UserDto request
    ){
        User user = userService.updateUser(id, UserMapper.toDomain(request));
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(UserMapper.toResponse(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable @Positive long id){
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> findAll(){
        List<UserDto> users = userService.findAll().stream().map(UserMapper::toResponse).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(users);
    }

}
