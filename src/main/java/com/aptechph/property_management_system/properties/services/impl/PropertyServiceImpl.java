package com.aptechph.property_management_system.properties.services.impl;

import com.aptechph.property_management_system.common.exception.ResourceNotFoundException;
import com.aptechph.property_management_system.properties.dto.PropertyRequestDto;
import com.aptechph.property_management_system.properties.dto.PropertyResponseDto;
import com.aptechph.property_management_system.properties.mapper.PropertyMapper;
import com.aptechph.property_management_system.properties.model.Properties;
import com.aptechph.property_management_system.properties.repository.PropertyRepository;
import com.aptechph.property_management_system.properties.services.PropertyService;
import com.aptechph.property_management_system.properties.services.CloudinaryService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyMapper propertyMapper;
    private final CloudinaryService cloudinaryService;

    public PropertyServiceImpl(PropertyRepository propertyRepository,
                               PropertyMapper propertyMapper,
                               CloudinaryService cloudinaryService) {
        this.propertyRepository = propertyRepository;
        this.propertyMapper = propertyMapper;
        this.cloudinaryService = cloudinaryService;
    }

    @Override
    public PropertyResponseDto createProperty(PropertyRequestDto request) {
        List<String> imageUrls;

        try {
            imageUrls = cloudinaryService.uploadImages(request.getImages());
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload images", e);
        }

        Properties entity = propertyMapper.toEntity(request);
        entity.setImageUrls(imageUrls);

        Properties saved = propertyRepository.save(entity);
        return propertyMapper.toDto(saved);
    }

    @Override
    public PropertyResponseDto getPropertyById(Long id) {
        Properties property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));
        return propertyMapper.toDto(property);
    }

    @Override
    public List<PropertyResponseDto> getAllProperties() {
        return propertyRepository.findAll().stream()
                .map(propertyMapper::toDto)
                .toList();
    }

    @Override
    public PropertyResponseDto updateProperty(Long id, PropertyRequestDto request) {
        Properties property = propertyRepository.findById(id)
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

        Properties updated = propertyRepository.save(property);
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
