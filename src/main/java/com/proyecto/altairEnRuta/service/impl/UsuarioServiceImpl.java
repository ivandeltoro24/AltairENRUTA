package com.proyecto.altairEnRuta.service.impl;

import java.util.List;
import com.proyecto.altairEnRuta.dtos.UsuarioRequestDto;
import com.proyecto.altairEnRuta.dtos.UsuarioResponseDto;
import com.proyecto.altairEnRuta.entities.Usuario;
import com.proyecto.altairEnRuta.repository.UsuarioRepository;
import com.proyecto.altairEnRuta.service.UsuarioService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
	private UsuarioRepository usuarioRepository;
	
	public UsuarioServiceImpl(UsuarioRepository usuarioRepository){
		this.usuarioRepository = usuarioRepository;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<UsuarioResponseDto> mostrarTodosLosUsuarios() {
		return usuarioRepository.findAll().stream().map(this::convertirUsuarioCogido).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public UsuarioResponseDto buscarUsuarioPorId(Integer id_usuario) {
		Usuario usuarioEncontrado = usuarioRepository.findById(id_usuario).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			return convertirUsuarioCogido(usuarioEncontrado);

	}

	@Override
	@Transactional(readOnly = true)
	public UsuarioResponseDto buscarUsuarioPorDni(String dni) {
		Usuario usuarioEncontrado = usuarioRepository.findByDni(dni).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			return convertirUsuarioCogido(usuarioEncontrado);
	}

	@Override
	@Transactional(readOnly = true)
	public UsuarioResponseDto buscarUsuarioPorContrasenia(String contrasenia) {
		Usuario usuarioEncontrado = usuarioRepository.findByContrasenia(contrasenia).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			return convertirUsuarioCogido(usuarioEncontrado);
	}

	@Override
	@Transactional
	public UsuarioResponseDto crearUsuario(UsuarioRequestDto creacion) {
		Usuario nuevoUsuario = new Usuario();
			nuevoUsuario.setUsuario(creacion.usuario());
			nuevoUsuario.setContrasenia(creacion.contrasenia());
			nuevoUsuario.setNombre(creacion.nombre());
			nuevoUsuario.setApellidos(creacion.apellidos());
			nuevoUsuario.setDni(creacion.dni());
			nuevoUsuario.setTlf(creacion.tlf());
			nuevoUsuario.setClase(creacion.clase());
			nuevoUsuario.setEdad(creacion.edad());
			nuevoUsuario.setAutorizacion_legal(creacion.autorizacion_legal());
				usuarioRepository.save(nuevoUsuario);
					return convertirUsuarioCogido(nuevoUsuario);
	}

	@Override
	@Transactional
	public UsuarioResponseDto editarUsuarioPorId(Integer id_usuario, UsuarioRequestDto datosActualizados) {
		Usuario usuarioEncontrado = usuarioRepository.findById(id_usuario).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			usuarioEncontrado.setUsuario(datosActualizados.usuario());
			usuarioEncontrado.setContrasenia(datosActualizados.contrasenia());
			usuarioEncontrado.setNombre(datosActualizados.nombre());
			usuarioEncontrado.setApellidos(datosActualizados.apellidos());
			usuarioEncontrado.setDni(datosActualizados.dni());
			usuarioEncontrado.setTlf(datosActualizados.tlf());
			usuarioEncontrado.setClase(datosActualizados.clase());
			usuarioEncontrado.setEdad(datosActualizados.edad());
			usuarioEncontrado.setAutorizacion_legal(datosActualizados.autorizacion_legal());
				usuarioRepository.save(usuarioEncontrado);
					return convertirUsuarioCogido(usuarioEncontrado);
	}

	@Override
	@Transactional
	public UsuarioResponseDto editarUsuarioPorDni(String dni, UsuarioRequestDto datosActualizados) {
		Usuario usuarioEncontrado = usuarioRepository.findByDni(dni).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			usuarioEncontrado.setUsuario(datosActualizados.usuario());
			usuarioEncontrado.setContrasenia(datosActualizados.contrasenia());
			usuarioEncontrado.setNombre(datosActualizados.nombre());
			usuarioEncontrado.setApellidos(datosActualizados.apellidos());
			usuarioEncontrado.setDni(datosActualizados.dni());
			usuarioEncontrado.setTlf(datosActualizados.tlf());
			usuarioEncontrado.setClase(datosActualizados.clase());
			usuarioEncontrado.setEdad(datosActualizados.edad());
			usuarioEncontrado.setAutorizacion_legal(datosActualizados.autorizacion_legal());
				usuarioRepository.save(usuarioEncontrado);
					return convertirUsuarioCogido(usuarioEncontrado);
	}

	@Override
	@Transactional
	public UsuarioResponseDto editarUsuarioPorContrasenia(String contrasenia, UsuarioRequestDto datosActualizados) {
		Usuario usuarioEncontrado = usuarioRepository.findByContrasenia(contrasenia).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			usuarioEncontrado.setUsuario(datosActualizados.usuario());
			usuarioEncontrado.setContrasenia(datosActualizados.contrasenia());
			usuarioEncontrado.setNombre(datosActualizados.nombre());
			usuarioEncontrado.setApellidos(datosActualizados.apellidos());
			usuarioEncontrado.setDni(datosActualizados.dni());
			usuarioEncontrado.setTlf(datosActualizados.tlf());
			usuarioEncontrado.setClase(datosActualizados.clase());
			usuarioEncontrado.setEdad(datosActualizados.edad());
			usuarioEncontrado.setAutorizacion_legal(datosActualizados.autorizacion_legal());
				usuarioRepository.save(usuarioEncontrado);
					return convertirUsuarioCogido(usuarioEncontrado);
	}

	@Override
	@Transactional
	public void eliminarUsuarioPorId(Integer id_usuario) {
		Usuario usuarioEncontrado = usuarioRepository.findById(id_usuario).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			usuarioRepository.delete(usuarioEncontrado);
	}

	@Override
	@Transactional
	public void eliminarUsuarioPorDni(String dni) {
		Usuario usuarioEncontrado = usuarioRepository.findByDni(dni).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			usuarioRepository.delete(usuarioEncontrado);

	}

	@Override
	@Transactional
	public void eliminarUsuarioPorContrasenia(String contrasenia) {
		Usuario usuarioEncontrado = usuarioRepository.findByContrasenia(contrasenia).orElseThrow(() -> new RuntimeException("Profesor no encontrado."));
			usuarioRepository.delete(usuarioEncontrado);
	}

	private UsuarioResponseDto convertirUsuarioCogido(Usuario usuarioCogido) {
		return new UsuarioResponseDto(
				usuarioCogido.getId_usuario(),
				usuarioCogido.getUsuario(),
				usuarioCogido.getContrasenia(),
				usuarioCogido.getNombre(),
				usuarioCogido.getApellidos(),
				usuarioCogido.getDni(),
				usuarioCogido.getTlf(),
				usuarioCogido.getClase(),
				usuarioCogido.getEdad(),
				usuarioCogido.getAutorizacion_legal()
		);
	}
}
