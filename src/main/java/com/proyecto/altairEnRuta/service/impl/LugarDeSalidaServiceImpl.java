package com.proyecto.altairEnRuta.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.altairEnRuta.dtos.LugarDeSalidaRequestDto;
import com.proyecto.altairEnRuta.dtos.LugarDeSalidaResponseDto;
import com.proyecto.altairEnRuta.entities.LugarDeSalida;
import com.proyecto.altairEnRuta.repository.LugarDeSalidaDto;
import com.proyecto.altairEnRuta.service.LugarDeSalidaService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LugarDeSalidaServiceImpl implements LugarDeSalidaService {
	private LugarDeSalidaDto lugarDeSalidaRepository;

	public LugarDeSalidaServiceImpl(LugarDeSalidaDto lugarDeSalidaRepository) {
		this.lugarDeSalidaRepository = lugarDeSalidaRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<LugarDeSalidaResponseDto> mostrarTodosLosLugaresDeSalida() {
		return lugarDeSalidaRepository.findAll().stream().map(this::convertirLugarCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public LugarDeSalidaResponseDto buscarLugarDeSalidaPorId(Integer id_lugarDeSalida) {
		LugarDeSalida lugarEncontrado = lugarDeSalidaRepository.findById(id_lugarDeSalida).orElseThrow(() -> new RuntimeException("Lugar de salida no encontrado."));
			return convertirLugarCogido(lugarEncontrado);
	}

	@Override
	@Transactional
	public LugarDeSalidaResponseDto crearLugarDeSalida(LugarDeSalidaRequestDto creacion) {
		LugarDeSalida nuevoLugar = new LugarDeSalida();
			nuevoLugar.setNombre(creacion.nombre());
			nuevoLugar.setDireccion(creacion.direccion());
			nuevoLugar.setCiudad(creacion.ciudad());
			nuevoLugar.setProvincia(creacion.provincia());
			nuevoLugar.setPais(creacion.pais());
				lugarDeSalidaRepository.save(nuevoLugar);
					return convertirLugarCogido(nuevoLugar);
	}

	@Override
	@Transactional
	public LugarDeSalidaResponseDto editarLugarDeSalidaPorId(Integer id_lugarDeSalida, LugarDeSalidaRequestDto datosActualizados) {
		LugarDeSalida lugarEncontrado = lugarDeSalidaRepository.findById(id_lugarDeSalida).orElseThrow(() -> new RuntimeException("Lugar de salida no encontrado."));
			lugarEncontrado.setNombre(datosActualizados.nombre());
			lugarEncontrado.setDireccion(datosActualizados.direccion());
			lugarEncontrado.setCiudad(datosActualizados.ciudad());
			lugarEncontrado.setProvincia(datosActualizados.provincia());
			lugarEncontrado.setPais(datosActualizados.pais());
				lugarDeSalidaRepository.save(lugarEncontrado);
					return convertirLugarCogido(lugarEncontrado);
	}

	@Override
	@Transactional
	public void eliminarLugarDeSalidaPorId(Integer id_lugarDeSalida) {
		LugarDeSalida lugarEncontrado = lugarDeSalidaRepository.findById(id_lugarDeSalida).orElseThrow(() -> new RuntimeException("Lugar de salida no encontrado."));
			lugarDeSalidaRepository.delete(lugarEncontrado);
	}

	private LugarDeSalidaResponseDto convertirLugarCogido(LugarDeSalida lugarCogido) {
		return new LugarDeSalidaResponseDto(
				lugarCogido.getId_lugarDeSalida(),
				lugarCogido.getNombre(),
				lugarCogido.getDireccion(),
				lugarCogido.getCiudad(),
				lugarCogido.getProvincia(),
				lugarCogido.getPais()
		);
	}

}
