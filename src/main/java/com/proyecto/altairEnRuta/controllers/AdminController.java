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

import com.proyecto.altairEnRuta.dtos.AdminRequestDto;
import com.proyecto.altairEnRuta.dtos.AdminResponseDto;
import com.proyecto.altairEnRuta.service.AdminService;

@RestController
@RequestMapping("/administradores")
public class AdminController {
	private AdminService adminService;

	public AdminController(AdminService adminService) {
		this.adminService = adminService;
	}

	@GetMapping
	public ResponseEntity<List<AdminResponseDto>> mostrarTodosLosAdministradores() {
		return ResponseEntity.ok(adminService.mostrarTodosLosAdministradores());
	}

	@PostMapping
	public ResponseEntity<AdminResponseDto> crearAdmin(@RequestBody AdminRequestDto creacion) {
		return ResponseEntity.ok(adminService.crearAdmin(creacion));
	}

	@GetMapping("/{id_admin}")
	public ResponseEntity<AdminResponseDto> buscarAdminPorId(@PathVariable("id_admin") Integer id_admin) {
		return ResponseEntity.ok(adminService.buscarAdminPorId(id_admin));
	}

	@PutMapping("/{id_admin}")
	public ResponseEntity<AdminResponseDto> editarAdminPorId(
			@PathVariable("id_admin") Integer id_admin,
			@RequestBody AdminRequestDto datosActualizados) {
		return ResponseEntity.ok(adminService.editarCursoPorId(id_admin, datosActualizados));
	}

	@DeleteMapping("/{id_admin}")
	public ResponseEntity<Void> eliminarAdminPorId(@PathVariable("id_admin") Integer id_admin) {
		adminService.eliminarAdminPorId(id_admin);
		return ResponseEntity.noContent().build();
	}
}
