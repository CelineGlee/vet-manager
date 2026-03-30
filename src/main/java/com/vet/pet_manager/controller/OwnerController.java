package com.vet.pet_manager.controller;

import com.vet.pet_manager.model.Owner;
import com.vet.pet_manager.model.dto.OwnerDTO;
import com.vet.pet_manager.service.OwnerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
@CrossOrigin(origins = "*")
public class OwnerController {
    private final OwnerService ownerService;

    public OwnerController (OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @GetMapping
    public List<OwnerDTO> getAllOwners(){
        return ownerService.getAllOwnersDto();
    }

    @PostMapping
    public ResponseEntity<Owner> createOwner(@RequestBody Owner owner){
        Owner saved = ownerService.saveOwner(owner);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
