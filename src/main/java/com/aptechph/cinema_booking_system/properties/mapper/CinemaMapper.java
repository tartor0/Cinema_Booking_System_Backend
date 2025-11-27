package com.aptechph.cinema_booking_system.properties.mapper;

import com.aptechph.cinema_booking_system.properties.dto.CinemaRequestDto;
import com.aptechph.cinema_booking_system.properties.dto.CinemaResponseDto;
import com.aptechph.cinema_booking_system.properties.model.Cinema;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CinemaMapper {
    Cinema toEntity(CinemaRequestDto dto);
    CinemaResponseDto toDto(Cinema entity);
}
