package com.aptechph.cinema_booking_system.properties.mapper;

import com.aptechph.cinema_booking_system.properties.dto.CinemaRequestDto;
import com.aptechph.cinema_booking_system.properties.dto.CinemaResponseDto;
import com.aptechph.cinema_booking_system.properties.model.Cinema;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CinemaMapper {

    @Mapping(target = "posterUrls", ignore = true)
    @Mapping(target = "trailerUrl", ignore = true)
    @Mapping(target = "id", ignore = true)
    Cinema toEntity(CinemaRequestDto dto);

    CinemaResponseDto toDto(Cinema entity);
}
