package com.proyecto.altairEnRuta.dtos;

public record LugarDeSalidaResponseDto(
	Integer id_lugarDeSalida,
    String nombre,
    String direccion,
    String ciudad,
    String provincia,
    String pais
) {}
