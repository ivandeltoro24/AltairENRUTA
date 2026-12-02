package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.ViajeRequestDto;
import com.proyecto.altairEnRuta.dtos.ViajeResponseDto;

public interface ViajeService {
	List<ViajeResponseDto> mostrarTodosLosViajes();

	ViajeResponseDto buscarViajePorId(Integer id_viaje);

	ViajeResponseDto crearViaje(ViajeRequestDto creacion);

	ViajeResponseDto editarViajePorId(Integer id_viaje, ViajeRequestDto datosActualizados);

	void eliminarViajePorId(Integer id_viaje);
}
