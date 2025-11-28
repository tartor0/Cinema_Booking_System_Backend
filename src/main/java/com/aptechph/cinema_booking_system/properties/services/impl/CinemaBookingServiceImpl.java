package com.aptechph.cinema_booking_system.properties.services.impl;

import com.aptechph.cinema_booking_system.common.exception.ResourceNotFoundException;
import com.aptechph.cinema_booking_system.properties.dto.CinemaRequestDto;
import com.aptechph.cinema_booking_system.properties.dto.CinemaResponseDto;
import com.aptechph.cinema_booking_system.properties.mapper.CinemaMapper;
import com.aptechph.cinema_booking_system.properties.model.Cinema;
import com.aptechph.cinema_booking_system.properties.repository.CinemaBookingRepository;
import com.aptechph.cinema_booking_system.properties.services.CinemaBookingService;
import com.aptechph.cinema_booking_system.properties.services.CloudinaryService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@Transactional
public class CinemaBookingServiceImpl implements CinemaBookingService {

    private final CinemaBookingRepository cinemaBookingRepository;
    private final CinemaMapper cinemaMapper;
    private final CloudinaryService cloudinaryService;

    public CinemaBookingServiceImpl(CinemaBookingRepository cinemaBookingRepository,
                                    CinemaMapper cinemaMapper,
                                    CloudinaryService cloudinaryService) {
        this.cinemaBookingRepository = cinemaBookingRepository;
        this.cinemaMapper = cinemaMapper;
        this.cloudinaryService = cloudinaryService;
    }

    @Override
    public CinemaResponseDto createCinemaBooking(CinemaRequestDto request) {

        Cinema cinema = cinemaMapper.toEntity(request);

        // Upload files AFTER mapping
        if (request.getPosters() != null && !request.getPosters().isEmpty()) {
            try {
                List<String> posterUrls = cloudinaryService.uploadImages(request.getPosters());
                cinema.setPosterUrls(posterUrls);  // Set AFTER entity creation
                System.out.println("Uploaded posters: " + posterUrls);
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload posters", e);
            }
        }

        if (request.getTrailer() != null && !request.getTrailer().isEmpty()) {
            try {
                String trailerUrl = cloudinaryService.uploadVideo(request.getTrailer());
                cinema.setTrailerUrl(trailerUrl);  // Set AFTER entity creation
                System.out.println("Uploaded trailer: " + trailerUrl);
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload trailer", e);
            }
        }

        Cinema saved = cinemaBookingRepository.save(cinema);

        // Debug print
        System.out.println("Saved posterUrls: " + saved.getPosterUrls());
        System.out.println("Saved trailerUrl: " + saved.getTrailerUrl());

        return cinemaMapper.toDto(saved);
    }

    @Override
    public CinemaResponseDto getCinemaBookingById(Long id) {
        Cinema cinema = cinemaBookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));
        return cinemaMapper.toDto(cinema);
    }

    @Override
    public List<CinemaResponseDto> getAllCinemaBookings() {
        return cinemaBookingRepository.findAll().stream()
                .map(cinemaMapper::toDto)
                .toList();
    }

    @Override
    public CinemaResponseDto updateCinemaBooking(Long id, CinemaRequestDto request) {
        Cinema cinema = cinemaBookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        // Map simple fields
        cinema.setTitle(request.getTitle());
        cinema.setDescription(request.getDescription());
        cinema.setGenre(request.getGenre());
        cinema.setDuration(request.getDuration());
        cinema.setRating(request.getRating());
        cinema.setReleaseDate(request.getReleaseDate());
        cinema.setDirector(request.getDirector());
        cinema.setProducer(request.getProducer());
        cinema.setWriter(request.getWriter());
        cinema.setAverageRating(request.getAverageRating());
        cinema.setStateOfMovie(request.getStateOfMovie());
        cinema.setAgeRestriction(request.getAgeRestriction());
        cinema.setPlotSummary(request.getPlotSummary());
        cinema.setBasePrice(request.getBasePrice());
        cinema.setBookingStartDate(request.getBookingStartDate());
        cinema.setBookingEndDate(request.getBookingEndDate());
        cinema.setTotalBookings(request.getTotalBookings());
        cinema.setAvailableAtLocations(request.getAvailableAtLocations());
        cinema.setCast(request.getCast());

        // Handle images (posters)
        if (request.getPosters() != null && !request.getPosters().isEmpty()) {
            try {
                List<String> posterUrls = cloudinaryService.uploadImages(request.getPosters());
                cinema.setPosterUrls(posterUrls);
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload images", e);
            }
        }

        // Handle trailer upload
        if (request.getTrailer() != null && !request.getTrailer().isEmpty()) {
            try {
                String trailerUrl = cloudinaryService.uploadVideo(request.getTrailer());
                cinema.setTrailerUrl(trailerUrl);
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload trailer", e);
            }
        }


        Cinema updated = cinemaBookingRepository.save(cinema);
        return cinemaMapper.toDto(updated);
    }


    @Override
    public void deleteCinemaBooking(Long id) {
        if (!cinemaBookingRepository.existsById(id)) {
            throw new ResourceNotFoundException("Property not found with id: " + id);
        }
        cinemaBookingRepository.deleteById(id);
    }
}
