package com.example.demo_open_api_generator.controller;

import com.example.openapigenerator.api.PetApi;
import com.example.openapigenerator.dto.ApiResponseDto;
import com.example.openapigenerator.dto.PetDto;
import com.example.openapigenerator.dto.TagDto;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(version = "1")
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
        var petDto = new PetDto();
        petDto.setId(petId);
        petDto.setName("Cat");
        petDto.setPhotoUrls(List.of("url1", "url2"));
        petDto.setTags(List.of(new TagDto(1L, "tag1"), new TagDto(2L, "tag2")));
        petDto.setStatus(PetDto.StatusEnum.PENDING);
        return ResponseEntity.ok(petDto);
    }

    @Override
    public ResponseEntity<PetDto> updatePet(PetDto petDto) {
        return null;
    }

    @Override
    public ResponseEntity<Void> updatePetWithForm(Long petId, String name, String status) {
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<ApiResponseDto> uploadFile(Long petId, String additionalMetadata, Resource body) {
        return null;
    }
}
