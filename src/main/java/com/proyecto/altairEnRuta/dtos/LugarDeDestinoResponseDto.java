package com.proyecto.altairEnRuta.dtos;

public record LugarDeDestinoResponseDto(
	Integer id_lugarDeDestino,
	String nombre,
	String direccion,
	String ciudad,
	String provincia,
	String pais
){}
