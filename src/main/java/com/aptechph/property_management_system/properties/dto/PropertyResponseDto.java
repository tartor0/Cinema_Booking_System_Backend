package com.aptechph.property_management_system.properties.dto;

import lombok.Data;

import java.util.List;

@Data
public class PropertyResponseDto {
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
