package com.aptechph.cinema_booking_system.properties.services;

import com.aptechph.cinema_booking_system.properties.dto.CinemaRequestDto;
import com.aptechph.cinema_booking_system.properties.dto.CinemaResponseDto;

import java.util.List;

public interface CinemaBookingService {
    CinemaResponseDto createCinemaBooking(CinemaRequestDto request);
    CinemaResponseDto getCinemaBookingById(Long id);
    List<CinemaResponseDto> getAllCinemaBookings();
    CinemaResponseDto updateCinemaBooking(Long id, CinemaRequestDto request);
    void deleteCinemaBooking(Long id);
}
