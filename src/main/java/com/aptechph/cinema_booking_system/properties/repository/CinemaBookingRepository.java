package com.aptechph.cinema_booking_system.properties.repository;

import com.aptechph.cinema_booking_system.properties.model.Cinema;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CinemaBookingRepository extends JpaRepository<Cinema, Long> {
}
