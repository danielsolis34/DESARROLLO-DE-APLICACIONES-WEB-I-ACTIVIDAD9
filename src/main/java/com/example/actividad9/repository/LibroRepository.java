package com.example.actividad9.repository;

import com.example.actividad9.model.Libro;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Repository
public class LibroRepository {
    
    private final Map<Long, Libro> libros = new HashMap<>();
    private Long currentId = 1L;
  
    public LibroRepository() {
        inicializarDatos();
    }
  
    private void inicializarDatos() {
        Libro libro1 = Libro.builder()
                .id(currentId++)
                .titulo("Clean Code")
                .autor("Robert C. Martin")
                .isbn("978-0132350884")
                .precio(42.99)
                .fechaPublicacion(LocalDate.of(2008, 8, 1))
                .fechaCreacion(LocalDateTime.now().minusDays(10))
                .fechaActualizacion(LocalDateTime.now().minusDays(5))
                .stock(15)
                .editorial("Prentice Hall")
                .categoria("Programación")
                .build();
        
        Libro libro2 = Libro.builder()
                .id(currentId++)
                .titulo("Effective Java")
                .autor("Joshua Bloch")
                .isbn("978-0134685991")
                .precio(49.99)
                .fechaPublicacion(LocalDate.of(2018, 1, 6))
                .fechaCreacion(LocalDateTime.now().minusDays(8))
                .fechaActualizacion(LocalDateTime.now().minusDays(3))
                .stock(20)
                .editorial("Addison-Wesley")
                .categoria("Java")
                .build();
        
        Libro libro3 = Libro.builder()
                .id(currentId++)
                .titulo("Design Patterns")
                .autor("Gang of Four")
                .isbn("978-0201633610")
                .precio(54.99)
                .fechaPublicacion(LocalDate.of(1994, 10, 31))
                .fechaCreacion(LocalDateTime.now().minusDays(6))
                .fechaActualizacion(LocalDateTime.now().minusDays(2))
                .stock(10)
                .editorial("Addison-Wesley")
                .categoria("Diseño de Software")
                .build();
        
       
        libros.put(libro1.getId(), libro1);
        libros.put(libro2.getId(), libro2);
        libros.put(libro3.getId(), libro3);
    }

    public Collection<Libro> findAll() {
        return new ArrayList<>(libros.values());
    }
    

    public Optional<Libro> findById(Long id) {
        return Optional.ofNullable(libros.get(id));
    }
    
   
    public Libro save(Libro libro) {
        if (libro.getId() == null) {
            libro.setId(currentId++);
            libro.setFechaCreacion(LocalDateTime.now());
        }
        libro.setFechaActualizacion(LocalDateTime.now());
        
      
        libros.put(libro.getId(), libro);
        return libro;
    }
    
 
    public Optional<Libro> update(Long id, Libro libroActualizado) {
        if (libros.containsKey(id)) {
            libroActualizado.setId(id);
            libroActualizado.setFechaActualizacion(LocalDateTime.now());
            
            Libro libroOriginal = libros.get(id);
            libroActualizado.setFechaCreacion(libroOriginal.getFechaCreacion());
            
            libros.put(id, libroActualizado);
            return Optional.of(libroActualizado);
        }
        return Optional.empty();
    }
    
    public boolean deleteById(Long id) {
        return libros.remove(id) != null;
    }
    
    public boolean existsById(Long id) {
        return libros.containsKey(id);
    }
    
    public long count() {
        return libros.size();
    }
}