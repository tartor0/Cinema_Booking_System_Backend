package com.aptechph.property_management_system.properties.mapper;

import com.aptechph.property_management_system.properties.dto.PropertyRequestDto;
import com.aptechph.property_management_system.properties.dto.PropertyResponseDto;
import com.aptechph.property_management_system.properties.model.Properties;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PropertyMapper {
    Properties toEntity(PropertyRequestDto dto);
    PropertyResponseDto toDto(Properties entity);
}
