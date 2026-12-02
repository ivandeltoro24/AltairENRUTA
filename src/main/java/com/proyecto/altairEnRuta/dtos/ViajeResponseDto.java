package com.proyecto.altairEnRuta.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public record ViajeResponseDto(
	Integer id_viaje,
	Double km,
	Double precio,
	LocalTime horaDeSalida,
	LocalTime horaDeLlegada,
	LocalDate fechaDeSalida
) {}
