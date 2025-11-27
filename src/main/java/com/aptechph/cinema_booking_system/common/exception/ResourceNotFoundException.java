package com.aptechph.cinema_booking_system.common.exception;

public class ResourceNotFoundException  extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
        }
}