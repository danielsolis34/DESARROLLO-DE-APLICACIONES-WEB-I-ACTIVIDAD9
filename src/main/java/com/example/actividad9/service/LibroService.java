package com.example.actividad9.service;

import com.example.actividad9.exception.LibroNotFoundException;
import com.example.actividad9.model.Libro;
import com.example.actividad9.repository.LibroRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class LibroService {

	private final LibroRepository libroRepository;

	public Collection<Libro> obtenerTodos() {
		log.info("Obteniendo todos los libros");
		return libroRepository.findAll();
	}

	public Libro obtenerPorId(Long id) {
		log.info("Buscando libro con ID: {}", id);
		return libroRepository.findById(id)
				.orElseThrow(() -> new LibroNotFoundException("Libro no encontrado con ID: " + id));
	}

	public Libro crear(Libro libro) {
		log.info("Creando nuevo libro: {}", libro.getTitulo());
		libro.setId(null);
		return libroRepository.save(libro);
	}

	public Libro actualizar(Long id, Libro libro) {
		log.info("Actualizando libro con ID: {}", id);

		if (!libroRepository.existsById(id)) {
			throw new LibroNotFoundException("Libro no encontrado con ID: " + id);
		}

		return libroRepository.update(id, libro)
				.orElseThrow(() -> new LibroNotFoundException("Error al actualizar libro con ID: " + id));
	}

	public Libro actualizarParcial(Long id, Map<String, Object> cambios) {
		log.info("Actualizando parcialmente libro con ID: {}", id);

		Libro libroExistente = obtenerPorId(id);

		cambios.forEach((campo, valor) -> {
			switch (campo) {
			case "titulo" -> libroExistente.setTitulo((String) valor);
			case "autor" -> libroExistente.setAutor((String) valor);
			case "isbn" -> libroExistente.setIsbn((String) valor);
			case "precio" ->
				libroExistente.setPrecio(valor instanceof Integer ? ((Integer) valor).doubleValue() : (Double) valor);
			case "stock" -> libroExistente.setStock((Integer) valor);
			case "editorial" -> libroExistente.setEditorial((String) valor);
			case "categoria" -> libroExistente.setCategoria((String) valor);
			default -> log.warn("Campo desconocido: {}", campo);
			}
		});

		libroExistente.setFechaActualizacion(LocalDateTime.now());
		return libroRepository.save(libroExistente);
	}

	public void eliminar(Long id) {
		log.info("Eliminando libro con ID: {}", id);

		if (!libroRepository.existsById(id)) {
			throw new LibroNotFoundException("Libro no encontrado con ID: " + id);
		}

		libroRepository.deleteById(id);
	}

	public List<Libro> buscarPorCategoria(String categoria) {
		log.info("Buscando libros de categoría: {}", categoria);

		return libroRepository.findAll().stream()
				.filter(libro -> libro.getCategoria() != null && libro.getCategoria().equalsIgnoreCase(categoria))
				.toList();
	}

	public Map<String, Object> obtenerEstadisticas() {
		log.info("Calculando estadísticas de libros");

		Collection<Libro> todosLosLibros = libroRepository.findAll();

		Map<String, Object> estadisticas = new HashMap<>();

		estadisticas.put("totalLibros", todosLosLibros.size());
		estadisticas.put("totalStock", todosLosLibros.stream().mapToInt(Libro::getStock).sum());
		estadisticas.put("precioPromedio", todosLosLibros.stream().mapToDouble(Libro::getPrecio).average().orElse(0.0));

		Map<String, Long> librosPorCategoria = new HashMap<>();
		todosLosLibros.forEach(libro -> {
			String cat = libro.getCategoria();
			librosPorCategoria.put(cat, librosPorCategoria.getOrDefault(cat, 0L) + 1);
		});
		estadisticas.put("librosPorCategoria", librosPorCategoria);
		estadisticas.put("fechaConsulta", LocalDateTime.now());

		return estadisticas;
	}
}