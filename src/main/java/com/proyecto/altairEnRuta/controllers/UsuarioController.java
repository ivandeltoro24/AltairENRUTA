package com.proyecto.altairEnRuta.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.altairEnRuta.dtos.UsuarioRequestDto;
import com.proyecto.altairEnRuta.dtos.UsuarioResponseDto;
import com.proyecto.altairEnRuta.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
private UsuarioService usuarioService;
	
	public UsuarioController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}
	
	@GetMapping
	public ResponseEntity<List<UsuarioResponseDto>> mostrarTodosLosUsuarios(){
		return ResponseEntity.ok(usuarioService.mostrarTodosLosUsuarios());
	}
	
	@PostMapping
	public ResponseEntity<UsuarioResponseDto> crearUsuario(@RequestBody UsuarioRequestDto creacion){
		return ResponseEntity.ok(usuarioService.crearUsuario(creacion));
	}
	
	@GetMapping("/{id_carnet}")
	public ResponseEntity<UsuarioResponseDto> buscarUsuarioPorId(@PathVariable("id_carnet") Integer id_usuario){
		return ResponseEntity.ok(usuarioService.buscarUsuarioPorId(id_usuario));
	}
	
	@GetMapping("/dni-reflejado/{dniReflejado}")
	public ResponseEntity<UsuarioResponseDto> buscarUsuarioPorDni(@PathVariable("dniReflejado") String dni){
		return ResponseEntity.ok(usuarioService.buscarUsuarioPorDni(dni));
	}
	
	@GetMapping("/contrasenia/{contrasenia}")
	public ResponseEntity<UsuarioResponseDto> buscarUsuarioPorContrasenia(@PathVariable("contrasenia") String contrasenia){
		return ResponseEntity.ok(usuarioService.buscarUsuarioPorContrasenia(contrasenia));
	}
	
	@PutMapping("/{id_carnet}")
	public ResponseEntity<UsuarioResponseDto> editarUsuarioPorId(
			@PathVariable("id_carnet") Integer id_usuario,
			@RequestBody UsuarioRequestDto datosActualizados){
		return ResponseEntity.ok(usuarioService.editarUsuarioPorId(id_usuario, datosActualizados));
	}
	
	@PutMapping("/dni-reflejado/{dniReflejado}")
	public ResponseEntity<UsuarioResponseDto> editarUsuarioPorDni(
			@PathVariable("dniReflejado") String dni,
			@RequestBody UsuarioRequestDto datosActualizados) {
		return ResponseEntity.ok(usuarioService.editarUsuarioPorDni(dni, datosActualizados));
	}
	
	@PutMapping("/contrasenia/{contrasenia}")
	public ResponseEntity<UsuarioResponseDto> editarUsuarioPorContrasenia(
			@PathVariable("contrasenia") String contrasenia,
			@RequestBody UsuarioRequestDto datosActualizados) {
		return ResponseEntity.ok(usuarioService.editarUsuarioPorContrasenia(contrasenia, datosActualizados));
	}
	
	@DeleteMapping("/{id_carnet}")
	public ResponseEntity<Void> eliminarPorId(@PathVariable("id_carnet") Integer id_usuario){
		usuarioService.eliminarUsuarioPorId(id_usuario);
			return ResponseEntity.noContent().build();
	}
	
	@DeleteMapping("/dni-reflejado/{dniReflejado}")
	public ResponseEntity<Object> eliminarPorDni(@PathVariable("dniReflejado") String dni){
		usuarioService.eliminarUsuarioPorDni(dni);
			return ResponseEntity.noContent().build();
	}
	
	@DeleteMapping("/contrasenia/{contrasenia}")
	public ResponseEntity<Object> eliminarUsuarioPorContrasenia(@PathVariable("contrasenia") String contrasenia){
		usuarioService.eliminarUsuarioPorContrasenia(contrasenia);
			return ResponseEntity.noContent().build();
	}
}
