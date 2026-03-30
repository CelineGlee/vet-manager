package com.vet.pet_manager.controller;

import com.vet.pet_manager.model.Owner;
import com.vet.pet_manager.model.Pet;
import com.vet.pet_manager.model.dto.PetDTO;
import com.vet.pet_manager.service.OwnerService;
import com.vet.pet_manager.service.PetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/pets")
@CrossOrigin(origins = "*")
public class PetController {
    private final PetService petService;

    public PetController (PetService petService) {
        this.petService = petService;
    }

    @GetMapping
    public List<PetDTO> getAllPets(){
        return petService.getAllPetsDto();
    }

    @PostMapping
    public ResponseEntity<Pet> createOwner(@RequestBody Pet pet){
        Pet saved = petService.savePet(pet);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
