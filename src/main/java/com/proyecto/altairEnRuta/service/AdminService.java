package com.proyecto.altairEnRuta.service;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.AdminRequestDto;
import com.proyecto.altairEnRuta.dtos.AdminResponseDto;

public interface AdminService {
	List<AdminResponseDto> mostrarTodosLosAdministradores();
	
	AdminResponseDto buscarAdminPorId(Integer id_admin);
	
	AdminResponseDto crearAdmin(AdminRequestDto creacion);

	AdminResponseDto editarCursoPorId(Integer id_admin, AdminRequestDto datosActualizados);
	
	void eliminarAdminPorId(Integer id_admin);
}
