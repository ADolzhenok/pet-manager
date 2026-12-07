package com.vda.pet_manager.conroller;

import com.vda.pet_manager.dto.PetDto;
import com.vda.pet_manager.model.Pet;
import com.vda.pet_manager.service.PetService;
import com.vda.pet_manager.utils.PetMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public ResponseEntity<PetDto> createPet(@RequestBody @Valid PetDto request){
        Pet createdPet = petService.createPet(PetMapper.toDomain(request));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(PetMapper.toResponse(createdPet));
    }

    @GetMapping
    public ResponseEntity<List<PetDto>> findAll(){
        List<PetDto> pets = petService.findAll().stream().map(PetMapper::toResponse).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pets);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetDto> updatePet(
            @PathVariable @Positive long id,
            @RequestBody @Valid PetDto request
    ){
        Pet pet = petService.updatePet(id, PetMapper.toDomain(request));
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(PetMapper.toResponse(pet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable @Positive long id){
        petService.deletePet(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
