package com.proyecto.altairEnRuta.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.altairEnRuta.dtos.Viaje_PasajeRequestDto;
import com.proyecto.altairEnRuta.dtos.Viaje_PasajeroResponseDto;
import com.proyecto.altairEnRuta.service.Viaje_PasajeroService;

@RestController
@RequestMapping("/viajes-pasajeros")
public class Viaje_PasajeroController {
	private Viaje_PasajeroService viajePasajeroService;

	public Viaje_PasajeroController(Viaje_PasajeroService viajePasajeroService) {
		this.viajePasajeroService = viajePasajeroService;
	}

	@GetMapping
	public ResponseEntity<List<Viaje_PasajeroResponseDto>> mostrarTodosLosViajesPasajeros() {
		return ResponseEntity.ok(viajePasajeroService.mostrarTodosLosViajesPasajeros());
	}

	@PostMapping
	public ResponseEntity<Viaje_PasajeroResponseDto> crearViajePasajero(
			@RequestBody Viaje_PasajeRequestDto creacion) {
		return ResponseEntity.ok(viajePasajeroService.crearViajePasajero(creacion));
	}

	@GetMapping("/{id_viajePasajero}")
	public ResponseEntity<Viaje_PasajeroResponseDto> buscarViajePasajeroPorId(
			@PathVariable("id_viajePasajero") Integer id_viajePasajero) {
		return ResponseEntity.ok(viajePasajeroService.buscarViajePasajeroPorId(id_viajePasajero));
	}

	@PutMapping("/{id_viajePasajero}")
	public ResponseEntity<Viaje_PasajeroResponseDto> editarViajePasajeroPorId(
			@PathVariable("id_viajePasajero") Integer id_viajePasajero,
			@RequestBody Viaje_PasajeRequestDto datosActualizados) {
		return ResponseEntity.ok(viajePasajeroService.editarViajePasajeroPorId(
				id_viajePasajero, datosActualizados));
	}

	@DeleteMapping("/{id_viajePasajero}")
	public ResponseEntity<Void> eliminarViajePasajeroPorId(
			@PathVariable("id_viajePasajero") Integer id_viajePasajero) {
		viajePasajeroService.eliminarViajePasajeroPorId(id_viajePasajero);
		return ResponseEntity.noContent().build();
	}
}
