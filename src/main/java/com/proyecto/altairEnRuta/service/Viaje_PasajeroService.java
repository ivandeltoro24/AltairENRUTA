package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.Viaje_PasajeRequestDto;
import com.proyecto.altairEnRuta.dtos.Viaje_PasajeroResponseDto;

public interface Viaje_PasajeroService {
	List<Viaje_PasajeroResponseDto> mostrarTodosLosViajesPasajeros();

	Viaje_PasajeroResponseDto buscarViajePasajeroPorId(Integer id_viajePasajero);

	Viaje_PasajeroResponseDto crearViajePasajero(Viaje_PasajeRequestDto creacion);

	Viaje_PasajeroResponseDto editarViajePasajeroPorId(Integer id_viajePasajero, Viaje_PasajeRequestDto datosActualizados);

	void eliminarViajePasajeroPorId(Integer id_viajePasajero);
}
