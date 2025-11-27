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

    private final CinemaBookingRepository propertyRepository;
    private final CinemaMapper propertyMapper;
    private final CloudinaryService cloudinaryService;

    public CinemaBookingServiceImpl(CinemaBookingRepository propertyRepository,
                                    CinemaMapper propertyMapper,
                                    CloudinaryService cloudinaryService) {
        this.propertyRepository = propertyRepository;
        this.propertyMapper = propertyMapper;
        this.cloudinaryService = cloudinaryService;
    }

    @Override
    public CinemaResponseDto createProperty(CinemaRequestDto request) {
        List<String> imageUrls;

        try {
            imageUrls = cloudinaryService.uploadImages(request.getImages());
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload images", e);
        }

        Cinema entity = propertyMapper.toEntity(request);
        entity.setImageUrls(imageUrls);

        Cinema saved = propertyRepository.save(entity);
        return propertyMapper.toDto(saved);
    }

    @Override
    public CinemaResponseDto getPropertyById(Long id) {
        Cinema property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));
        return propertyMapper.toDto(property);
    }

    @Override
    public List<CinemaResponseDto> getAllProperties() {
        return propertyRepository.findAll().stream()
                .map(propertyMapper::toDto)
                .toList();
    }

    @Override
    public CinemaResponseDto updateProperty(Long id, CinemaRequestDto request) {
        Cinema property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));

        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setPrice(request.getPrice());
        property.setLocation(request.getLocation());
        property.setBeds(request.getBeds());
        property.setBaths(request.getBaths());
        property.setRooms(request.getRooms());
        property.setTotalSquareFeet(request.getTotalSquareFeet());
        property.setStatus(request.getStatus());

        if (request.getImages() != null && !request.getImages().isEmpty()) {
            try {
                List<String> imageUrls = cloudinaryService.uploadImages(request.getImages());
                property.setImageUrls(imageUrls);
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload images", e);
            }
        }

        Cinema updated = propertyRepository.save(property);
        return propertyMapper.toDto(updated);
    }

    @Override
    public void deleteProperty(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Property not found with id: " + id);
        }
        propertyRepository.deleteById(id);
    }
}
