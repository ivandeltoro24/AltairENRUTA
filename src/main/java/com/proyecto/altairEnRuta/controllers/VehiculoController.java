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

import com.proyecto.altairEnRuta.dtos.VehiculoRequestDto;
import com.proyecto.altairEnRuta.dtos.VehiculoResponseDto;
import com.proyecto.altairEnRuta.service.VehiculoService;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {
	private VehiculoService vehiculoService;

	public VehiculoController(VehiculoService vehiculoService) {
		this.vehiculoService = vehiculoService;
	}

	@GetMapping
	public ResponseEntity<List<VehiculoResponseDto>> mostrarTodosLosVehiculos() {
		return ResponseEntity.ok(vehiculoService.mostrarTodosLosVehiculos());
	}

	@PostMapping
	public ResponseEntity<VehiculoResponseDto> crearVehiculo(@RequestBody VehiculoRequestDto creacion) {
		return ResponseEntity.ok(vehiculoService.crearVehiculo(creacion));
	}

	@GetMapping("/{id_vehiculo}")
	public ResponseEntity<VehiculoResponseDto> buscarVehiculoPorId(
			@PathVariable("id_vehiculo") Integer id_vehiculo) {
		return ResponseEntity.ok(vehiculoService.buscarVehiculoPorId(id_vehiculo));
	}

	@GetMapping("/matricula/{matricula}")
	public ResponseEntity<VehiculoResponseDto> buscarVehiculoPorMatricula(
			@PathVariable("matricula") String matricula) {
		return ResponseEntity.ok(vehiculoService.buscarVehiculoPorMatricula(matricula));
	}

	@PutMapping("/{id_vehiculo}")
	public ResponseEntity<VehiculoResponseDto> editarVehiculoPorId(
			@PathVariable("id_vehiculo") Integer id_vehiculo,
			@RequestBody VehiculoRequestDto datosActualizados) {
		return ResponseEntity.ok(vehiculoService.editarVehiculoPorId(id_vehiculo, datosActualizados));
	}

	@PutMapping("/matricula/{matricula}")
	public ResponseEntity<VehiculoResponseDto> editarVehiculoPorMatricula(
			@PathVariable("matricula") String matricula,
			@RequestBody VehiculoRequestDto datosActualizados) {
		return ResponseEntity.ok(vehiculoService.editarVehiculoPorMatricula(matricula, datosActualizados));
	}

	@DeleteMapping("/{id_vehiculo}")
	public ResponseEntity<Void> eliminarVehiculoPorId(@PathVariable("id_vehiculo") Integer id_vehiculo) {
		vehiculoService.eliminarVehiculoPorId(id_vehiculo);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/matricula/{matricula}")
	public ResponseEntity<Void> eliminarVehiculoPorMatricula(@PathVariable("matricula") String matricula) {
		vehiculoService.eliminarVehiculoPorMatricula(matricula);
		return ResponseEntity.noContent().build();
	}
}
