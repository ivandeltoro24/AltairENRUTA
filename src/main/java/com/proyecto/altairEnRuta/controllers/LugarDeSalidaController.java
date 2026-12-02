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

import com.proyecto.altairEnRuta.dtos.LugarDeSalidaRequestDto;
import com.proyecto.altairEnRuta.dtos.LugarDeSalidaResponseDto;
import com.proyecto.altairEnRuta.service.LugarDeSalidaService;

@RestController
@RequestMapping("/lugares-salida")
public class LugarDeSalidaController {
	private LugarDeSalidaService lugarDeSalidaService;

	public LugarDeSalidaController(LugarDeSalidaService lugarDeSalidaService) {
		this.lugarDeSalidaService = lugarDeSalidaService;
	}

	@GetMapping
	public ResponseEntity<List<LugarDeSalidaResponseDto>> mostrarTodosLosLugaresDeSalida() {
		return ResponseEntity.ok(lugarDeSalidaService.mostrarTodosLosLugaresDeSalida());
	}

	@PostMapping
	public ResponseEntity<LugarDeSalidaResponseDto> crearLugarDeSalida(@RequestBody LugarDeSalidaRequestDto creacion) {
		return ResponseEntity.ok(lugarDeSalidaService.crearLugarDeSalida(creacion));
	}

	@GetMapping("/{id_lugarDeSalida}")
	public ResponseEntity<LugarDeSalidaResponseDto> buscarLugarDeSalidaPorId(
			@PathVariable("id_lugarDeSalida") Integer id_lugarDeSalida) {
		return ResponseEntity.ok(lugarDeSalidaService.buscarLugarDeSalidaPorId(id_lugarDeSalida));
	}

	@PutMapping("/{id_lugarDeSalida}")
	public ResponseEntity<LugarDeSalidaResponseDto> editarLugarDeSalidaPorId(
			@PathVariable("id_lugarDeSalida") Integer id_lugarDeSalida,
			@RequestBody LugarDeSalidaRequestDto datosActualizados) {
		return ResponseEntity.ok(lugarDeSalidaService.editarLugarDeSalidaPorId(id_lugarDeSalida, datosActualizados));
	}

	@DeleteMapping("/{id_lugarDeSalida}")
	public ResponseEntity<Void> eliminarLugarDeSalidaPorId(
			@PathVariable("id_lugarDeSalida") Integer id_lugarDeSalida) {
		lugarDeSalidaService.eliminarLugarDeSalidaPorId(id_lugarDeSalida);
		return ResponseEntity.noContent().build();
	}
}
