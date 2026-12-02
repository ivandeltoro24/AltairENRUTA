package com.proyecto.altairEnRuta.dtos;

public record VehiculoResponseDto(
	Integer id_vehiculo,
	String tipoVehiculo,
    String marca,
    String modelo,
    String color,
    Integer plazasDisponibles,
    String matricula
) {}
