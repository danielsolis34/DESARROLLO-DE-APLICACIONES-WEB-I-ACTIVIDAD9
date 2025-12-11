package com.example.actividad9.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/cors")
@Slf4j
public class CorsExampleController {
    
   
    @GetMapping("/test")
    public ResponseEntity<Map<String, Object>> testCors() {
        log.info("GET /api/cors/test - Petición CORS simple recibida");
        
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "CORS funciona correctamente");
        respuesta.put("metodo", "GET");
        respuesta.put("requierePreflight", false);
        respuesta.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(respuesta);
    }
    
   
    @PostMapping("/data")
    public ResponseEntity<Map<String, Object>> recibirDatos(
            @RequestBody Map<String, Object> datos) {
        
        log.info("POST /api/cors/data - Petición con Preflight recibida");
        log.info("Datos recibidos: {}", datos);
        
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Datos recibidos correctamente");
        respuesta.put("metodo", "POST");
        respuesta.put("requierePreflight", true);
        respuesta.put("razon", "Content-Type: application/json dispara Preflight");
        respuesta.put("datosRecibidos", datos);
        respuesta.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(respuesta);
    }
    
   
    @DeleteMapping("/resource/{id}")
    public ResponseEntity<Map<String, Object>> eliminarRecurso(
            @PathVariable Long id) {
        
        log.info("DELETE /api/cors/resource/{} - Petición con Preflight recibida", id);
        
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Recurso eliminado correctamente");
        respuesta.put("metodo", "DELETE");
        respuesta.put("requierePreflight", true);
        respuesta.put("razon", "DELETE siempre dispara Preflight");
        respuesta.put("idEliminado", id);
        respuesta.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(respuesta);
    }
    
    
    @PutMapping("/resource/{id}")
    public ResponseEntity<Map<String, Object>> actualizarRecurso(
            @PathVariable Long id,
            @RequestBody Map<String, Object> datos) {
        
        log.info("PUT /api/cors/resource/{} - Petición con Preflight recibida", id);
        log.info("Datos recibidos: {}", datos);
        
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Recurso actualizado correctamente");
        respuesta.put("metodo", "PUT");
        respuesta.put("requierePreflight", true);
        respuesta.put("razon", "PUT siempre dispara Preflight");
        respuesta.put("idActualizado", id);
        respuesta.put("datosActualizados", datos);
        respuesta.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(respuesta);
    }
    
   
    @GetMapping("/protected")
    public ResponseEntity<Map<String, Object>> recursoProtegido(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        
        log.info("GET /api/cors/protected - Petición con header personalizado recibida");
        log.info("Authorization header: {}", authHeader);
        
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Acceso a recurso protegido");
        respuesta.put("metodo", "GET");
        respuesta.put("requierePreflight", true);
        respuesta.put("razon", "Authorization header dispara Preflight");
        respuesta.put("authHeaderRecibido", authHeader != null);
        respuesta.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(respuesta);
    }
    
  
    @GetMapping("/preflight-info")
    public ResponseEntity<Map<String, Object>> informacionPreflight() {
        log.info("GET /api/cors/preflight-info - Solicitando información sobre Preflight");
        
        Map<String, Object> respuesta = new HashMap<>();
        
        
        Map<String, String> sinPreflight = new HashMap<>();
        sinPreflight.put("1", "GET simple sin headers personalizados");
        sinPreflight.put("2", "POST con Content-Type: application/x-www-form-urlencoded");
        sinPreflight.put("3", "POST con Content-Type: multipart/form-data");
        sinPreflight.put("4", "HEAD simple");
        
        
        Map<String, String> conPreflight = new HashMap<>();
        conPreflight.put("1", "Métodos: PUT, DELETE, PATCH");
        conPreflight.put("2", "POST con Content-Type: application/json");
        conPreflight.put("3", "Cualquier petición con headers personalizados (Authorization, etc.)");
        conPreflight.put("4", "Cualquier petición con Content-Type no estándar");
        
        respuesta.put("sinPreflight", sinPreflight);
        respuesta.put("conPreflight", conPreflight);
        respuesta.put("metodoPreflight", "OPTIONS");
        respuesta.put("headerPrincipal", "Access-Control-Allow-Origin");
        respuesta.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(respuesta);
    }
}