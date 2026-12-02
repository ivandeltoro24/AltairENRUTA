package com.proyecto.altairEnRuta.dtos;

public record LugarDeDestinoRequestDto(
	String nombre,
	String direccion,
	String ciudad,
	String provincia,
	String pais
) {}
