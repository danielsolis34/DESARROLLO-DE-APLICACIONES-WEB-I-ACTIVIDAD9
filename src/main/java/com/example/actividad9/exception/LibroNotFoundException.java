package com.example.actividad9.exception;

public class LibroNotFoundException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public LibroNotFoundException(String mensaje) {
        super(mensaje);
    }
    
    public LibroNotFoundException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}