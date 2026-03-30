package com.vet.pet_manager.service;

import com.vet.pet_manager.model.Owner;
import com.vet.pet_manager.model.dto.OwnerDTO;
import com.vet.pet_manager.repository.OwnerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class OwnerService {
    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository){
        this.ownerRepository = ownerRepository;
    }

    public OwnerDTO convertToDto (Owner owner) {
        return new OwnerDTO(
                owner.getFirstName(),
                owner.getLastName()
        );
    }

    // Get all owners
    public List<OwnerDTO> getAllOwnersDto(){
        return ownerRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // save new owner
    public Owner saveOwner(Owner owner){
        return ownerRepository.save(owner);
    }

    // get an owner
    public Owner getOwnerById(Long id) {
        return ownerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
    }
}
