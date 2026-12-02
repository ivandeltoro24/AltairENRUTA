package com.proyecto.altairEnRuta.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public record ViajeRequestDto(
	Double km,
	Double precio,
	LocalTime horaDeSalida,
	LocalTime horaDeLlegada,
	LocalDate fechaDeSalida
) {}
