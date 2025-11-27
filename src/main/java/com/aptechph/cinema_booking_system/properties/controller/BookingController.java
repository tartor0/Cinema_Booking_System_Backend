package com.aptechph.cinema_booking_system.properties.controller;

import com.aptechph.cinema_booking_system.properties.dto.CinemaRequestDto;
import com.aptechph.cinema_booking_system.properties.dto.CinemaResponseDto;
import com.aptechph.cinema_booking_system.properties.services.CinemaBookingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/properties")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    private final CinemaBookingService propertyService;
    private final ObjectMapper objectMapper;

    public BookingController(CinemaBookingService propertyService, ObjectMapper objectMapper) {
        this.propertyService = propertyService;
        this.objectMapper = objectMapper;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CinemaResponseDto> createProperty(
            @RequestParam("property") String propertyJson,
            @RequestParam(value = "images", required = false) List<MultipartFile> images) {

        try {
            // Parse JSON string to DTO
            CinemaRequestDto request = objectMapper.readValue(propertyJson, CinemaRequestDto.class);
            request.setImages(images);

            CinemaResponseDto response = propertyService.createProperty(request);
            return ResponseEntity.created(
                            URI.create("/api/v1/properties/" + response.getId()))
                    .body(response);
        } catch (Exception e) {
            throw new RuntimeException("Failed to process property data: " + e.getMessage(), e);
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CinemaResponseDto> updateProperty(
            @PathVariable Long id,
            @RequestParam("property") String propertyJson,
            @RequestParam(value = "images", required = false) List<MultipartFile> images) {

        try {
            CinemaRequestDto request = objectMapper.readValue(propertyJson, CinemaRequestDto.class);
            request.setImages(images);
            return ResponseEntity.ok(propertyService.updateProperty(id, request));
        } catch (Exception e) {
            throw new RuntimeException("Failed to process property data: " + e.getMessage(), e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CinemaResponseDto> getProperty(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @GetMapping
    public ResponseEntity<List<CinemaResponseDto>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
}