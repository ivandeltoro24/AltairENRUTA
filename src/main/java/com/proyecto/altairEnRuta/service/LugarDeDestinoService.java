package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.LugarDeDestinoRequestDto;
import com.proyecto.altairEnRuta.dtos.LugarDeDestinoResponseDto;

public interface LugarDeDestinoService {
	List<LugarDeDestinoResponseDto> mostrarTodosLosLugaresDeDestino();

	LugarDeDestinoResponseDto buscarLugarDeDestinoPorId(Integer id_lugarDeDestino);

	LugarDeDestinoResponseDto crearLugarDeDestino(LugarDeDestinoRequestDto creacion);

	LugarDeDestinoResponseDto editarLugarDeDestinoPorId(Integer id_lugarDeDestino, LugarDeDestinoRequestDto datosActualizados);

	void eliminarLugarDeDestinoPorId(Integer id_lugarDeDestino);
}
