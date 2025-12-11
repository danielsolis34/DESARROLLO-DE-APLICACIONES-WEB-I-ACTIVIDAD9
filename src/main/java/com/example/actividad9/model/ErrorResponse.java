package com.example.actividad9.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
    
    private LocalDateTime timestamp;
    
    private Integer status;
    private String error;
    private String mensaje;
    private String path;
    
    @Builder.Default
    private Map<String, String> erroresValidacion = new HashMap<>();
    
    public void agregarError(String campo, String mensaje) {
        this.erroresValidacion.put(campo, mensaje);
    }
}