package com.aptechph.cinema_booking_system.properties.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Cinema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private Integer duration;

    @Column(nullable = false)
    private String rating;

    @Column(name = "release_date", nullable = false)
    private LocalDate releaseDate;

    @ElementCollection
    @CollectionTable(name = "cinema_posters", joinColumns = @JoinColumn(name = "cinema_id"))
    @Column(name = "poster_url")
    private List<String> posterUrls;

    @Column(name = "trailer_url")
    private String trailerUrl;

    @ElementCollection
    @CollectionTable(name = "movie_cast", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "cast_member")
    private List<String> cast;

    @Column(nullable = false)
    private String director;

    private String producer;

    private String writer;

    @Column(name = "average_rating")
    private Double averageRating;

    @Column(name = "state_of_movie", nullable = false)
    private String stateOfMovie;

    @ElementCollection
    @CollectionTable(name = "movie_locations", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "location")
    private List<String> availableAtLocations;

    @Column(name = "age_restriction")
    private String ageRestriction;

    @Column(name = "plot_summary", columnDefinition = "TEXT")
    private String plotSummary;

    @Column(name = "base_price", nullable = false)
    private Double basePrice;

    @Column(name = "booking_start_date")
    private LocalDate bookingStartDate;

    @Column(name = "booking_end_date")
    private LocalDate bookingEndDate;

    @Column(name = "total_bookings", columnDefinition = "BIGINT DEFAULT 0")
    private Long totalBookings;
}