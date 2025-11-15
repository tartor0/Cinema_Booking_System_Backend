package com.aptechph.property_management_system.properties.services.impl;

import com.aptechph.property_management_system.common.exception.ResourceNotFoundException;
import com.aptechph.property_management_system.properties.dto.PropertyRequestDto;
import com.aptechph.property_management_system.properties.dto.PropertyResponseDto;
import com.aptechph.property_management_system.properties.mapper.PropertyMapper;
import com.aptechph.property_management_system.properties.model.Properties;
import com.aptechph.property_management_system.properties.repository.PropertyRepository;
import com.aptechph.property_management_system.properties.services.PropertyService;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class PropertyServiceImpl implements PropertyService {


    private final PropertyRepository propertyRepository;
    private final PropertyMapper propertyMapper;


    public PropertyServiceImpl(PropertyRepository propertyRepository, PropertyMapper propertyMapper) {
        this.propertyRepository = propertyRepository;
        this.propertyMapper = propertyMapper;
    }


    @Override
    public PropertyResponseDto createProperty(PropertyRequestDto request) {
        Properties entity = propertyMapper.toEntity(request);
        Properties saved = propertyRepository.save(entity);
        return propertyMapper.toDto(saved);
    }


    @Override
    public PropertyResponseDto getPropertyById(Long id) {
        Properties t = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        return propertyMapper.toDto(t);
    }


    @Override
    public List<PropertyResponseDto> getAllProperties() {
        return propertyRepository.findAll().stream().map(propertyMapper::toDto).toList();
    }


    @Override
    public PropertyResponseDto updateProperty(Long id, PropertyRequestDto request) {
        Properties t = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));
        t.setTitle(request.getTitle());
        t.setDescription(request.getDescription());
        t.setPrice(request.getPrice());
        t.setStatus(request.getStatus());
        t.setImage_url(request.getImage_url());
        Properties updated = propertyRepository.save(t);
        return propertyMapper.toDto(updated);
    }


    @Override
    public void deleteProperty(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Property not found with id: " + id);
        }
        propertyRepository.deleteById(id);}

}
