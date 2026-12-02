package com.proyecto.altairEnRuta.service.impl;

import java.util.List;

import com.proyecto.altairEnRuta.dtos.AdminRequestDto;
import com.proyecto.altairEnRuta.dtos.AdminResponseDto;
import com.proyecto.altairEnRuta.entities.Admin;
import com.proyecto.altairEnRuta.repository.AdminRepository;
import com.proyecto.altairEnRuta.service.AdminService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminServiceImpl implements AdminService {
	private AdminRepository adminRepository;

	public AdminServiceImpl(AdminRepository adminRepository) {
		this.adminRepository = adminRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<AdminResponseDto> mostrarTodosLosAdministradores() {
		return adminRepository.findAll().stream().map(this::convertirAdminCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public AdminResponseDto buscarAdminPorId(Integer id_admin) {
		Admin adminEncontrado = adminRepository.findById(id_admin)
				.orElseThrow(() -> new RuntimeException("Administrador no encontrado."));
		return convertirAdminCogido(adminEncontrado);
	}

	@Override
	@Transactional
	public AdminResponseDto crearAdmin(AdminRequestDto creacion) {
		Admin nuevoAdmin = new Admin();
		nuevoAdmin.setEsAdmin(creacion.esAdmin());
		adminRepository.save(nuevoAdmin);
		return convertirAdminCogido(nuevoAdmin);
	}

	@Override
	@Transactional
	public AdminResponseDto editarCursoPorId(Integer id_admin, AdminRequestDto datosActualizados) {
		Admin adminEncontrado = adminRepository.findById(id_admin)
				.orElseThrow(() -> new RuntimeException("Administrador no encontrado."));
		adminEncontrado.setEsAdmin(datosActualizados.esAdmin());
		adminRepository.save(adminEncontrado);
		return convertirAdminCogido(adminEncontrado);
	}

	@Override
	@Transactional
	public void eliminarAdminPorId(Integer id_admin) {
		Admin adminEncontrado = adminRepository.findById(id_admin)
				.orElseThrow(() -> new RuntimeException("Administrador no encontrado."));
		adminRepository.delete(adminEncontrado);
	}

	private AdminResponseDto convertirAdminCogido(Admin adminCogido) {
		return new AdminResponseDto(
				adminCogido.getId_admin(),
				adminCogido.isEsAdmin()
		);
	}

}
