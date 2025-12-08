package com.example.demo_open_api_generator.controller;

import com.example.openapigenerator.api.PetApi;
import com.example.openapigenerator.dto.ApiResponseDto;
import com.example.openapigenerator.dto.PetDto;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PetController implements PetApi {
    @Override
    public ResponseEntity<PetDto> addPet(PetDto petDto) {
        return null;
    }

    @Override
    public ResponseEntity<Void> deletePet(Long petId, String apiKey) {
        return null;
    }

    @Override
    public ResponseEntity<List<PetDto>> findPetsByStatus(String status) {
        return null;
    }

    @Override
    public ResponseEntity<List<PetDto>> findPetsByTags(List<String> tags) {
        return null;
    }

    @Override
    public ResponseEntity<PetDto> getPetById(Long petId) {
//        var petDto = new PetDto(1L, "Dog", null, null, null, PetDto.StatusEnum.AVAILABLE);
        var petDto = new PetDto();
        petDto.setId(2L);
        petDto.setName("Cat");
        petDto.setStatus(PetDto.StatusEnum.PENDING);
        return ResponseEntity.ok(petDto);
    }

    @Override
    public ResponseEntity<PetDto> updatePet(PetDto petDto) {
        return null;
    }

    @Override
    public ResponseEntity<Void> updatePetWithForm(Long petId, String name, String status) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponseDto> uploadFile(Long petId, String additionalMetadata, Resource body) {
        return null;
    }
}
