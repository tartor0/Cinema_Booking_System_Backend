package com.aptechph.cinema_booking_system.properties.services;

import com.aptechph.cinema_booking_system.properties.dto.CinemaRequestDto;
import com.aptechph.cinema_booking_system.properties.dto.CinemaResponseDto;

import java.util.List;

public interface CinemaBookingService {
    CinemaResponseDto createProperty(CinemaRequestDto request);
    CinemaResponseDto getPropertyById(Long id);
    List<CinemaResponseDto> getAllProperties();
    CinemaResponseDto updateProperty(Long id, CinemaRequestDto request);
    void deleteProperty(Long id);
}
