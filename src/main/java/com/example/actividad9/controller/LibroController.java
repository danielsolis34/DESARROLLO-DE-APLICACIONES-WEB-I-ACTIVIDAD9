package com.example.actividad9.controller;

import com.example.actividad9.model.Libro;
import com.example.actividad9.service.LibroService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
@Slf4j
public class LibroController {
    
    private final LibroService libroService;
    
   
    @GetMapping
    public ResponseEntity<Collection<Libro>> obtenerTodos() {
        log.info("GET /api/libros - Obteniendo todos los libros");
        Collection<Libro> libros = libroService.obtenerTodos();
        return ResponseEntity.ok(libros);
    }
    
   
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/libros/{} - Obteniendo libro por ID", id);
        Libro libro = libroService.obtenerPorId(id);
        return ResponseEntity.ok(libro);
    }
    
    
    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro libro) {
        log.info("POST /api/libros - Creando nuevo libro: {}", libro.getTitulo());
        Libro nuevoLibro = libroService.crear(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoLibro);
    }
    
   
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(
            @PathVariable Long id, 
            @RequestBody Libro libro) {
        log.info("PUT /api/libros/{} - Actualizando libro completo", id);
        Libro libroActualizado = libroService.actualizar(id, libro);
        return ResponseEntity.ok(libroActualizado);
    }
    
   
    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> cambios) {
        log.info("PATCH /api/libros/{} - Actualizando parcialmente", id);
        Libro libroActualizado = libroService.actualizarParcial(id, cambios);
        return ResponseEntity.ok(libroActualizado);
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/libros/{} - Eliminando libro", id);
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    
    
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<Collection<Libro>> buscarPorCategoria(
            @PathVariable String categoria) {
        log.info("GET /api/libros/categoria/{} - Buscando por categoría", categoria);
        Collection<Libro> libros = libroService.buscarPorCategoria(categoria);
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        log.info("GET /api/libros/estadisticas - Obteniendo estadísticas");
        Map<String, Object> estadisticas = libroService.obtenerEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }
}