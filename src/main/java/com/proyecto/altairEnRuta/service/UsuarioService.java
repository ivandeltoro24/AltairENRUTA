package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.UsuarioRequestDto;
import com.proyecto.altairEnRuta.dtos.UsuarioResponseDto;

public interface UsuarioService {
	List<UsuarioResponseDto> mostrarTodosLosUsuarios();
	
	UsuarioResponseDto buscarUsuarioPorId(Integer id_usuario);
	UsuarioResponseDto buscarUsuarioPorDni(String dni);
	UsuarioResponseDto buscarUsuarioPorContrasenia(String contrasenia);
	
	UsuarioResponseDto crearUsuario(UsuarioRequestDto creacion);

	UsuarioResponseDto editarUsuarioPorId(Integer id_usuario, UsuarioRequestDto datosActualizados);
	UsuarioResponseDto editarUsuarioPorDni(String dni, UsuarioRequestDto datosActualizados);
	UsuarioResponseDto editarUsuarioPorContrasenia(String contrasenia, UsuarioRequestDto datosActualizados);

	void eliminarUsuarioPorId(Integer id_usuario);
	void eliminarUsuarioPorDni(String dni);
	void eliminarUsuarioPorContrasenia(String contrasenia);
}
