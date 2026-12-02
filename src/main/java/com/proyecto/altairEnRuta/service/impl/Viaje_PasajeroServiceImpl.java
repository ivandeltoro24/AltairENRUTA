package com.proyecto.altairEnRuta.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.altairEnRuta.dtos.Viaje_PasajeRequestDto;
import com.proyecto.altairEnRuta.dtos.Viaje_PasajeroResponseDto;
import com.proyecto.altairEnRuta.entities.Viaje_Pasajero;
import com.proyecto.altairEnRuta.repository.Viaje_PasajeroRepository;
import com.proyecto.altairEnRuta.service.Viaje_PasajeroService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Viaje_PasajeroServiceImpl implements Viaje_PasajeroService {
	private Viaje_PasajeroRepository viajePasajeroRepository;

	public Viaje_PasajeroServiceImpl(Viaje_PasajeroRepository viajePasajeroRepository) {
		this.viajePasajeroRepository = viajePasajeroRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Viaje_PasajeroResponseDto> mostrarTodosLosViajesPasajeros() {
		return viajePasajeroRepository.findAll().stream().map(this::convertirViajePasajeroCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public Viaje_PasajeroResponseDto buscarViajePasajeroPorId(Integer id_viajePasajero) {
		Viaje_Pasajero viajePasajeroEncontrado = viajePasajeroRepository.findById(id_viajePasajero).orElseThrow(() -> new RuntimeException("Viaje-pasajero no encontrado."));
			return convertirViajePasajeroCogido(viajePasajeroEncontrado);
	}

	@Override
	@Transactional
	public Viaje_PasajeroResponseDto crearViajePasajero(Viaje_PasajeRequestDto creacion) {
		Viaje_Pasajero nuevoViajePasajero = new Viaje_Pasajero();
			nuevoViajePasajero.setFecha_reserva(LocalDateTime.now());
				viajePasajeroRepository.save(nuevoViajePasajero);
					return convertirViajePasajeroCogido(nuevoViajePasajero);
	}

	@Override
	@Transactional
	public Viaje_PasajeroResponseDto editarViajePasajeroPorId(Integer id_viajePasajero, Viaje_PasajeRequestDto datosActualizados) {
		Viaje_Pasajero viajePasajeroEncontrado = viajePasajeroRepository.findById(id_viajePasajero).orElseThrow(() -> new RuntimeException("Viaje-pasajero no encontrado."));
			viajePasajeroRepository.save(viajePasajeroEncontrado);
				return convertirViajePasajeroCogido(viajePasajeroEncontrado);
	}

	@Override
	@Transactional
	public void eliminarViajePasajeroPorId(Integer id_viajePasajero) {
		Viaje_Pasajero viajePasajeroEncontrado = viajePasajeroRepository.findById(id_viajePasajero).orElseThrow(() -> new RuntimeException("Viaje-pasajero no encontrado."));
			viajePasajeroRepository.delete(viajePasajeroEncontrado);
	}

	private Viaje_PasajeroResponseDto convertirViajePasajeroCogido(Viaje_Pasajero viajePasajeroCogido) {
		return new Viaje_PasajeroResponseDto(
				viajePasajeroCogido.getId_viajePasajero()
		);
	}

}
