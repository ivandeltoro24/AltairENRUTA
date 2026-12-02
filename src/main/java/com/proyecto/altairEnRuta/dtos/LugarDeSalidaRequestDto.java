package com.proyecto.altairEnRuta.dtos;

public record LugarDeSalidaRequestDto(
    String nombre,
    String direccion,
    String ciudad,
    String provincia,
    String pais
){}
