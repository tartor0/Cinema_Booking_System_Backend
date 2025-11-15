package com.aptechph.property_management_system.properties.services;

import com.aptechph.property_management_system.properties.dto.PropertyRequestDto;
import com.aptechph.property_management_system.properties.dto.PropertyResponseDto;

import java.util.List;

public interface PropertyService {
    PropertyResponseDto createProperty(PropertyRequestDto request);
    PropertyResponseDto getPropertyById(Long id);
    List<PropertyResponseDto> getAllProperties();
    PropertyResponseDto updateProperty(Long id, PropertyRequestDto request);
    void deleteProperty(Long id);
}
