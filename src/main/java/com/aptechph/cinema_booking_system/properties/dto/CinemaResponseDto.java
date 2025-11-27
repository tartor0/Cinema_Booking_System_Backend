package com.aptechph.cinema_booking_system.properties.dto;

import lombok.Data;

import java.util.List;

@Data
public class CinemaResponseDto {
    private Long id;
    private String title;
    private String description;
    private String price;
    private String status;
    private List<String> imageUrls;
    private String location;
    private Integer beds;
    private Integer baths;
    private Integer rooms;
    private Integer totalSquareFeet;
}
