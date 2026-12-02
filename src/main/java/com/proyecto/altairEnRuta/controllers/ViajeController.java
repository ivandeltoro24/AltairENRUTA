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

import com.proyecto.altairEnRuta.dtos.ViajeRequestDto;
import com.proyecto.altairEnRuta.dtos.ViajeResponseDto;
import com.proyecto.altairEnRuta.service.ViajeService;

@RestController
@RequestMapping("/viajes")
public class ViajeController {
	private ViajeService viajeService;

	public ViajeController(ViajeService viajeService) {
		this.viajeService = viajeService;
	}

	@GetMapping
	public ResponseEntity<List<ViajeResponseDto>> mostrarTodosLosViajes() {
		return ResponseEntity.ok(viajeService.mostrarTodosLosViajes());
	}

	@PostMapping
	public ResponseEntity<ViajeResponseDto> crearViaje(@RequestBody ViajeRequestDto creacion) {
		return ResponseEntity.ok(viajeService.crearViaje(creacion));
	}

	@GetMapping("/{id_viaje}")
	public ResponseEntity<ViajeResponseDto> buscarViajePorId(@PathVariable("id_viaje") Integer id_viaje) {
		return ResponseEntity.ok(viajeService.buscarViajePorId(id_viaje));
	}

	@PutMapping("/{id_viaje}")
	public ResponseEntity<ViajeResponseDto> editarViajePorId(
			@PathVariable("id_viaje") Integer id_viaje,
			@RequestBody ViajeRequestDto datosActualizados) {
		return ResponseEntity.ok(viajeService.editarViajePorId(id_viaje, datosActualizados));
	}

	@DeleteMapping("/{id_viaje}")
	public ResponseEntity<Void> eliminarViajePorId(@PathVariable("id_viaje") Integer id_viaje) {
		viajeService.eliminarViajePorId(id_viaje);
		return ResponseEntity.noContent().build();
	}
}
