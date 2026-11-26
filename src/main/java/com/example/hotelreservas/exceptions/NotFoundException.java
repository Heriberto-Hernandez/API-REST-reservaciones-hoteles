package com.example.hotelreservas.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(Long id) {
        super("No se encuentra el recurso con id"+id);
    }
}
