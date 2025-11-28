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
@RequestMapping("/api/v1/cinemas")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    private final CinemaBookingService cinemaBookingService;
    private final ObjectMapper objectMapper;

    public BookingController(CinemaBookingService cinemaBookingService, ObjectMapper objectMapper) {
        this.cinemaBookingService = cinemaBookingService;
        this.objectMapper = objectMapper;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CinemaResponseDto> createCinemaBooking(
            @RequestParam("cinemaBooking") String propertyJson,
            @RequestParam(value = "trailer", required = false) MultipartFile trailer,
            @RequestParam(value = "posters", required = false) List<MultipartFile> posters) {

        try {
            CinemaRequestDto request = objectMapper.readValue(propertyJson, CinemaRequestDto.class);
            request.setTrailer(trailer);
            request.setPosters(posters);

            CinemaResponseDto response = cinemaBookingService.createCinemaBooking(request);
            return ResponseEntity.created(
                            URI.create("/api/v1/cinemas/" + response.getId()))
                    .body(response);
        } catch (Exception e) {
            throw new RuntimeException("Failed to process cinema data: " + e.getMessage(), e);
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CinemaResponseDto> updateCinemaBooking(
            @PathVariable Long id,
            @RequestParam("cinemaBooking") String propertyJson,
            @RequestParam(value = "trailer", required = false) MultipartFile trailer,
            @RequestParam(value = "posters", required = false) List<MultipartFile> posters) {

        try {
            CinemaRequestDto request = objectMapper.readValue(propertyJson, CinemaRequestDto.class);
            request.setTrailer(trailer);
            request.setPosters(posters);
            return ResponseEntity.ok(cinemaBookingService.updateCinemaBooking(id, request));
        } catch (Exception e) {
            throw new RuntimeException("Failed to process cinema data: " + e.getMessage(), e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CinemaResponseDto> getCinemaBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(cinemaBookingService.getCinemaBookingById(id));
    }

    @GetMapping
    public ResponseEntity<List<CinemaResponseDto>> getAllCinemaBookings() {
        return ResponseEntity.ok(cinemaBookingService.getAllCinemaBookings());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCinemaBooking(@PathVariable Long id) {
        cinemaBookingService.deleteCinemaBooking(id);
        return ResponseEntity.noContent().build();
    }
}