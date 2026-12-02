package com.proyecto.altairEnRuta.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.altairEnRuta.entities.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Integer> {
	boolean existsByMatricula(String matricula);
	Optional<Vehiculo> findByMatricula(String matricula);
	void deleteByMatricula(String matricula);
	int countByMatricula(String matricula);
}
