package com.aptechph.property_management_system.properties.controller;

import com.aptechph.property_management_system.properties.dto.PropertyRequestDto;
import com.aptechph.property_management_system.properties.dto.PropertyResponseDto;
import com.aptechph.property_management_system.properties.services.PropertyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/properties")
@CrossOrigin(origins = "http://localhost:5173")
public class PropertyController {

    private final PropertyService propertyService;
    private final ObjectMapper objectMapper;

    public PropertyController(PropertyService propertyService, ObjectMapper objectMapper) {
        this.propertyService = propertyService;
        this.objectMapper = objectMapper;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PropertyResponseDto> createProperty(
            @RequestParam("property") String propertyJson,
            @RequestParam(value = "images", required = false) List<MultipartFile> images) {

        try {
            // Parse JSON string to DTO
            PropertyRequestDto request = objectMapper.readValue(propertyJson, PropertyRequestDto.class);
            request.setImages(images);

            PropertyResponseDto response = propertyService.createProperty(request);
            return ResponseEntity.created(
                            URI.create("/api/v1/properties/" + response.getId()))
                    .body(response);
        } catch (Exception e) {
            throw new RuntimeException("Failed to process property data: " + e.getMessage(), e);
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PropertyResponseDto> updateProperty(
            @PathVariable Long id,
            @RequestParam("property") String propertyJson,
            @RequestParam(value = "images", required = false) List<MultipartFile> images) {

        try {
            PropertyRequestDto request = objectMapper.readValue(propertyJson, PropertyRequestDto.class);
            request.setImages(images);
            return ResponseEntity.ok(propertyService.updateProperty(id, request));
        } catch (Exception e) {
            throw new RuntimeException("Failed to process property data: " + e.getMessage(), e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponseDto> getProperty(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @GetMapping
    public ResponseEntity<List<PropertyResponseDto>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
}