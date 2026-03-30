package com.vet.pet_manager.service;

import com.vet.pet_manager.model.Pet;
import com.vet.pet_manager.model.dto.PetDTO;
import com.vet.pet_manager.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {
    private final PetRepository petRepository;

    public PetService(PetRepository petRepository){
        this.petRepository = petRepository;
    }

    public PetDTO convertToDto (Pet pet){
        return new PetDTO(
          pet.getName(),
          pet.getType()
        );
    }

    // get all pets
    public List<PetDTO> getAllPetsDto(){
        return petRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // create new pet
    public Pet savePet(Pet pet){
        return petRepository.save(pet);
    }
}
