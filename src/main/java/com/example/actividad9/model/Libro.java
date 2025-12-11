package com.example.actividad9.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Libro {
    
    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private Double precio;
    
    private LocalDate fechaPublicacion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    
    private Integer stock;
    private String editorial;
    private String categoria;
}