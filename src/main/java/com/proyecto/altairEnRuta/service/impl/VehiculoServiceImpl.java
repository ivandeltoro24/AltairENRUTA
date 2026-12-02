package com.proyecto.altairEnRuta.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.altairEnRuta.dtos.VehiculoRequestDto;
import com.proyecto.altairEnRuta.dtos.VehiculoResponseDto;
import com.proyecto.altairEnRuta.entities.Vehiculo;
import com.proyecto.altairEnRuta.repository.VehiculoRepository;
import com.proyecto.altairEnRuta.service.VehiculoService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VehiculoServiceImpl implements VehiculoService {
	private VehiculoRepository vehiculoRepository;

	public VehiculoServiceImpl(VehiculoRepository vehiculoRepository) {
		this.vehiculoRepository = vehiculoRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<VehiculoResponseDto> mostrarTodosLosVehiculos() {
		return vehiculoRepository.findAll().stream().map(this::convertirVehiculoCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public VehiculoResponseDto buscarVehiculoPorId(Integer id_vehiculo) {
		Vehiculo vehiculoEncontrado = vehiculoRepository.findById(id_vehiculo).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado."));
			return convertirVehiculoCogido(vehiculoEncontrado);
	}

	@Override
	@Transactional(readOnly = true)
	public VehiculoResponseDto buscarVehiculoPorMatricula(String matricula) {
		Vehiculo vehiculoEncontrado = vehiculoRepository.findByMatricula(matricula).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado."));
			return convertirVehiculoCogido(vehiculoEncontrado);
	}

	@Override
	@Transactional
	public VehiculoResponseDto crearVehiculo(VehiculoRequestDto creacion) {
		Vehiculo nuevoVehiculo = new Vehiculo();
			nuevoVehiculo.setMarca(creacion.marca());
			nuevoVehiculo.setModelo(creacion.modelo());
			nuevoVehiculo.setColor(creacion.color());
			nuevoVehiculo.setPlazasDisponibles(creacion.plazasDisponibles());
			nuevoVehiculo.setMatricula(creacion.matricula());
				vehiculoRepository.save(nuevoVehiculo);
					return convertirVehiculoCogido(nuevoVehiculo);
	}

	@Override
	@Transactional
	public VehiculoResponseDto editarVehiculoPorId(Integer id_vehiculo, VehiculoRequestDto datosActualizados) {
		Vehiculo vehiculoEncontrado = vehiculoRepository.findById(id_vehiculo).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado."));
			vehiculoEncontrado.setMarca(datosActualizados.marca());
			vehiculoEncontrado.setModelo(datosActualizados.modelo());
			vehiculoEncontrado.setColor(datosActualizados.color());
			vehiculoEncontrado.setPlazasDisponibles(datosActualizados.plazasDisponibles());
			vehiculoEncontrado.setMatricula(datosActualizados.matricula());
				vehiculoRepository.save(vehiculoEncontrado);
						return convertirVehiculoCogido(vehiculoEncontrado);
	}

	@Override
	@Transactional
	public VehiculoResponseDto editarVehiculoPorMatricula(String matricula, VehiculoRequestDto datosActualizados) {
		Vehiculo vehiculoEncontrado = vehiculoRepository.findByMatricula(matricula).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado."));
			vehiculoEncontrado.setMarca(datosActualizados.marca());
			vehiculoEncontrado.setModelo(datosActualizados.modelo());
			vehiculoEncontrado.setColor(datosActualizados.color());
			vehiculoEncontrado.setPlazasDisponibles(datosActualizados.plazasDisponibles());
			vehiculoEncontrado.setMatricula(datosActualizados.matricula());
				vehiculoRepository.save(vehiculoEncontrado);
					return convertirVehiculoCogido(vehiculoEncontrado);
	}

	@Override
	@Transactional
	public void eliminarVehiculoPorId(Integer id_vehiculo) {
		Vehiculo vehiculoEncontrado = vehiculoRepository.findById(id_vehiculo).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado."));
			vehiculoRepository.delete(vehiculoEncontrado);
	}

	@Override
	@Transactional
	public void eliminarVehiculoPorMatricula(String matricula) {
		Vehiculo vehiculoEncontrado = vehiculoRepository.findByMatricula(matricula).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado."));
			vehiculoRepository.delete(vehiculoEncontrado);
	}

	private VehiculoResponseDto convertirVehiculoCogido(Vehiculo vehiculoCogido) {
		return new VehiculoResponseDto(
				vehiculoCogido.getId_vehiculo(),
				vehiculoCogido.getTipoVehiculo(),
				vehiculoCogido.getMarca(),
				vehiculoCogido.getModelo(),
				vehiculoCogido.getColor(),
				vehiculoCogido.getPlazasDisponibles(),
				vehiculoCogido.getMatricula()
		);
	}
}
