package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.LugarDeSalidaRequestDto;
import com.proyecto.altairEnRuta.dtos.LugarDeSalidaResponseDto;

public interface LugarDeSalidaService {
	List<LugarDeSalidaResponseDto> mostrarTodosLosLugaresDeSalida();

	LugarDeSalidaResponseDto buscarLugarDeSalidaPorId(Integer id_lugarDeSalida);

	LugarDeSalidaResponseDto crearLugarDeSalida(LugarDeSalidaRequestDto creacion);

	LugarDeSalidaResponseDto editarLugarDeSalidaPorId(Integer id_lugarDeSalida, LugarDeSalidaRequestDto datosActualizados);

	void eliminarLugarDeSalidaPorId(Integer id_lugarDeSalida);
}
