package com.proyecto.altairEnRuta.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.altairEnRuta.dtos.LugarDeDestinoRequestDto;
import com.proyecto.altairEnRuta.dtos.LugarDeDestinoResponseDto;
import com.proyecto.altairEnRuta.entities.LugarDeDestino;
import com.proyecto.altairEnRuta.repository.LugarDeDestinoRepository;
import com.proyecto.altairEnRuta.service.LugarDeDestinoService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LugarDeDestinoServiceImpl implements LugarDeDestinoService {
	private LugarDeDestinoRepository lugarDeDestinoRepository;

	public LugarDeDestinoServiceImpl(LugarDeDestinoRepository lugarDeDestinoRepository) {
		this.lugarDeDestinoRepository = lugarDeDestinoRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<LugarDeDestinoResponseDto> mostrarTodosLosLugaresDeDestino() {
		return lugarDeDestinoRepository.findAll().stream().map(this::convertirLugarCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public LugarDeDestinoResponseDto buscarLugarDeDestinoPorId(Integer id_lugarDeDestino) {
		LugarDeDestino lugarEncontrado = lugarDeDestinoRepository.findById(id_lugarDeDestino).orElseThrow(() -> new RuntimeException("Lugar de destino no encontrado."));
			return convertirLugarCogido(lugarEncontrado);
	}

	@Override
	@Transactional
	public LugarDeDestinoResponseDto crearLugarDeDestino(LugarDeDestinoRequestDto creacion) {
		LugarDeDestino nuevoLugar = new LugarDeDestino();
			nuevoLugar.setNombre(creacion.nombre());
			nuevoLugar.setDireccion(creacion.direccion());
			nuevoLugar.setCiudad(creacion.ciudad());
			nuevoLugar.setProvincia(creacion.provincia());
			nuevoLugar.setPais(creacion.pais());
				lugarDeDestinoRepository.save(nuevoLugar);
					return convertirLugarCogido(nuevoLugar);
	}

	@Override
	@Transactional
	public LugarDeDestinoResponseDto editarLugarDeDestinoPorId(Integer id_lugarDeDestino, LugarDeDestinoRequestDto datosActualizados) {
		LugarDeDestino lugarEncontrado = lugarDeDestinoRepository.findById(id_lugarDeDestino).orElseThrow(() -> new RuntimeException("Lugar de destino no encontrado."));
			lugarEncontrado.setNombre(datosActualizados.nombre());
			lugarEncontrado.setDireccion(datosActualizados.direccion());
			lugarEncontrado.setCiudad(datosActualizados.ciudad());
			lugarEncontrado.setProvincia(datosActualizados.provincia());
			lugarEncontrado.setPais(datosActualizados.pais());
				lugarDeDestinoRepository.save(lugarEncontrado);
					return convertirLugarCogido(lugarEncontrado);
	}

	@Override
	@Transactional
	public void eliminarLugarDeDestinoPorId(Integer id_lugarDeDestino) {
		LugarDeDestino lugarEncontrado = lugarDeDestinoRepository.findById(id_lugarDeDestino).orElseThrow(() -> new RuntimeException("Lugar de destino no encontrado."));
			lugarDeDestinoRepository.delete(lugarEncontrado);
	}

	private LugarDeDestinoResponseDto convertirLugarCogido(LugarDeDestino lugarCogido) {
		return new LugarDeDestinoResponseDto(
				lugarCogido.getId_lugarDeDestino(),
				lugarCogido.getNombre(),
				lugarCogido.getDireccion(),
				lugarCogido.getCiudad(),
				lugarCogido.getProvincia(),
				lugarCogido.getPais()
		);
	}

}
