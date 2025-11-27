package com.aptechph.property_management_system.properties.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Data
public class PropertyRequestDto {
    @NotBlank(message = "title is required")
    private String title;
    private String description;
    private String price;
    private String status;
    private List<MultipartFile> images;
    private String location;
    private Integer beds;
    private Integer baths;
    private Integer rooms;
    private Integer totalSquareFeet;
}
