package com.proyecto.altairEnRuta.dtos;

public record VehiculoRequestDto(
    String marca,
    String modelo,
    String color,
    Integer plazasDisponibles,
    String matricula
) {}
