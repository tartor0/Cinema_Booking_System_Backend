package com.aptechph.cinema_booking_system.properties.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@Data
public class CinemaRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String genre;
    private Integer duration;
    private String rating;
    private LocalDate releaseDate;
    private List<MultipartFile> posters;
    private MultipartFile trailer;
    private List<String> cast;
    private String director;
    private String producer;
    private String writer;
    private Double averageRating;
    private String stateOfMovie; //state of movie coming out soon or not or smth
    private List<String> availableAtLocations;
    private String ageRestriction;
    private String plotSummary;
    private Double basePrice;
    private LocalDate bookingStartDate;
    private LocalDate bookingEndDate;
    private Long totalBookings;

}
