package com.proyecto.altairEnRuta.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.altairEnRuta.dtos.ViajeRequestDto;
import com.proyecto.altairEnRuta.dtos.ViajeResponseDto;
import com.proyecto.altairEnRuta.entities.Viaje;
import com.proyecto.altairEnRuta.repository.ViajeRepository;
import com.proyecto.altairEnRuta.service.ViajeService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ViajeServiceImpl implements ViajeService {
	private ViajeRepository viajeRepository;

	public ViajeServiceImpl(ViajeRepository viajeRepository) {
		this.viajeRepository = viajeRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<ViajeResponseDto> mostrarTodosLosViajes() {
		return viajeRepository.findAll().stream().map(this::convertirViajeCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public ViajeResponseDto buscarViajePorId(Integer id_viaje) {
		Viaje viajeEncontrado = viajeRepository.findById(id_viaje).orElseThrow(() -> new RuntimeException("Viaje no encontrado."));
			return convertirViajeCogido(viajeEncontrado);
	}

	@Override
	@Transactional
	public ViajeResponseDto crearViaje(ViajeRequestDto creacion) {
		Viaje nuevoViaje = new Viaje();
			nuevoViaje.setKm(creacion.km());
			nuevoViaje.setPrecio(creacion.precio());
			nuevoViaje.setHoraDeSalida(creacion.horaDeSalida());
			nuevoViaje.setHoraDeLlegada(creacion.horaDeLlegada());
			nuevoViaje.setFechaDeSalida(creacion.fechaDeSalida());
				viajeRepository.save(nuevoViaje);
					return convertirViajeCogido(nuevoViaje);
	}

	@Override
	@Transactional
	public ViajeResponseDto editarViajePorId(Integer id_viaje, ViajeRequestDto datosActualizados) {
		Viaje viajeEncontrado = viajeRepository.findById(id_viaje).orElseThrow(() -> new RuntimeException("Viaje no encontrado."));
			viajeEncontrado.setKm(datosActualizados.km());
			viajeEncontrado.setPrecio(datosActualizados.precio());
			viajeEncontrado.setHoraDeSalida(datosActualizados.horaDeSalida());
			viajeEncontrado.setHoraDeLlegada(datosActualizados.horaDeLlegada());
			viajeEncontrado.setFechaDeSalida(datosActualizados.fechaDeSalida());
				viajeRepository.save(viajeEncontrado);
					return convertirViajeCogido(viajeEncontrado);
	}

	@Override
	@Transactional
	public void eliminarViajePorId(Integer id_viaje) {
		Viaje viajeEncontrado = viajeRepository.findById(id_viaje).orElseThrow(() -> new RuntimeException("Viaje no encontrado."));
			viajeRepository.delete(viajeEncontrado);
	}

	private ViajeResponseDto convertirViajeCogido(Viaje viajeCogido) {
		return new ViajeResponseDto(
				viajeCogido.getId_viaje(),
				viajeCogido.getKm(),
				viajeCogido.getPrecio(),
				viajeCogido.getHoraDeSalida(),
				viajeCogido.getHoraDeLlegada(),
				viajeCogido.getFechaDeSalida()
		);
	}

}
