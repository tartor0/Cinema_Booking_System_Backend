package com.aptechph.property_management_system.properties.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PropertyRequestDto {
    @NotBlank(message = "title is required")
    private String title;
    private String description;
    private BigDecimal price;
    private String status;
    private String image_url;
}
