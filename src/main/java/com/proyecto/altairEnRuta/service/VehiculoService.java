package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.VehiculoRequestDto;
import com.proyecto.altairEnRuta.dtos.VehiculoResponseDto;

public interface VehiculoService {
	List<VehiculoResponseDto> mostrarTodosLosVehiculos();

	VehiculoResponseDto buscarVehiculoPorId(Integer id_vehiculo);
	VehiculoResponseDto buscarVehiculoPorMatricula(String matricula);

	VehiculoResponseDto crearVehiculo(VehiculoRequestDto creacion);

	VehiculoResponseDto editarVehiculoPorId(Integer id_vehiculo, VehiculoRequestDto datosActualizados);
	VehiculoResponseDto editarVehiculoPorMatricula(String matricula, VehiculoRequestDto datosActualizados);

	void eliminarVehiculoPorId(Integer id_vehiculo);
	void eliminarVehiculoPorMatricula(String matricula);
}
