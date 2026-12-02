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

import com.proyecto.altairEnRuta.dtos.LugarDeDestinoRequestDto;
import com.proyecto.altairEnRuta.dtos.LugarDeDestinoResponseDto;
import com.proyecto.altairEnRuta.service.LugarDeDestinoService;

@RestController
@RequestMapping("/lugares-destino")
public class LugarDeDestinoController {
	private LugarDeDestinoService lugarDeDestinoService;

	public LugarDeDestinoController(LugarDeDestinoService lugarDeDestinoService) {
		this.lugarDeDestinoService = lugarDeDestinoService;
	}

	@GetMapping
	public ResponseEntity<List<LugarDeDestinoResponseDto>> mostrarTodosLosLugaresDeDestino() {
		return ResponseEntity.ok(lugarDeDestinoService.mostrarTodosLosLugaresDeDestino());
	}

	@PostMapping
	public ResponseEntity<LugarDeDestinoResponseDto> crearLugarDeDestino(@RequestBody LugarDeDestinoRequestDto creacion) {
		return ResponseEntity.ok(lugarDeDestinoService.crearLugarDeDestino(creacion));
	}

	@GetMapping("/{id_lugarDeDestino}")
	public ResponseEntity<LugarDeDestinoResponseDto> buscarLugarDeDestinoPorId(
			@PathVariable("id_lugarDeDestino") Integer id_lugarDeDestino) {
		return ResponseEntity.ok(lugarDeDestinoService.buscarLugarDeDestinoPorId(id_lugarDeDestino));
	}

	@PutMapping("/{id_lugarDeDestino}")
	public ResponseEntity<LugarDeDestinoResponseDto> editarLugarDeDestinoPorId(
			@PathVariable("id_lugarDeDestino") Integer id_lugarDeDestino,
			@RequestBody LugarDeDestinoRequestDto datosActualizados) {
		return ResponseEntity.ok(lugarDeDestinoService.editarLugarDeDestinoPorId(id_lugarDeDestino, datosActualizados));
	}

	@DeleteMapping("/{id_lugarDeDestino}")
	public ResponseEntity<Void> eliminarLugarDeDestinoPorId(
			@PathVariable("id_lugarDeDestino") Integer id_lugarDeDestino) {
		lugarDeDestinoService.eliminarLugarDeDestinoPorId(id_lugarDeDestino);
		return ResponseEntity.noContent().build();
	}
}
