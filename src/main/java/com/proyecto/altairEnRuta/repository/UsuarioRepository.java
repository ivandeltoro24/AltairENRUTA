package com.proyecto.altairEnRuta.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.altairEnRuta.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
	boolean existsByDni(String dni);
	Optional<Usuario> findByDni(String dni);
	void deleteByDni(String dni);
	int countByDni(String dni);
	
	boolean existsByContrasenia(String contrasenia);
	Optional<Usuario> findByContrasenia(String contrasenia);
	void deleteByContrasenia(String contrasenia);
	int countByContrasenia(String contrasenia);
}
