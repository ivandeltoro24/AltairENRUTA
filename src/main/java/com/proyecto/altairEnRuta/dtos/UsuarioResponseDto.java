package com.proyecto.altairEnRuta.dtos;

public record UsuarioResponseDto(
	Integer id_usuario,
	String usuario,
	String contrasenia,
	String nombre,
	String apellidos,
	String dni,
	String tlf,
	String clase,
	Integer edad,
	String autorizacion_legal
) {}
