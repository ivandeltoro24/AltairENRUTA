package com.proyecto.altairEnRuta.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "Usuario", schema = "altairEnRuta", uniqueConstraints = {@UniqueConstraint(name = "uk_dni", columnNames = "dni"), @UniqueConstraint(name = "uk_contrasenia", columnNames = "contrasenia")})
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")private Integer id_usuario;
	
	@Column(name = "usuario", nullable = false, length = 30)private String usuario;
    @Column(name = "contrasenia", unique = true, nullable = false)private String contrasenia;
    @Column(name = "nombre", nullable = false, length = 40)private String nombre;
    @Column(name = "apellidos", nullable = false, length = 70)private String apellidos;
    @Column(name = "dni", unique = true, nullable = false)private String dni;
    @Column(name = "tlf", nullable = false, length = 9)private String tlf;
    @Column(name = "clase", nullable = false, length = 50)private String clase;
    @Column(name = "edad", nullable = false)private Integer edad;
    @Column(name = "autorizacionLegal")private String autorizacion_legal;
    @OneToMany(mappedBy = "conductor")private List<Vehiculo> vehiculos;
    @OneToMany(mappedBy = "pasajero")private List<Viaje_Pasajero> reservas;
    @OneToOne(mappedBy = "usuario")private Admin admin;

    public Usuario() {
    	
    }

	public Integer getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(Integer id_usuario) {
		this.id_usuario = id_usuario;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getTlf() {
		return tlf;
	}

	public void setTlf(String tlf) {
		this.tlf = tlf;
	}

	public String getClase() {
		return clase;
	}

	public void setClase(String clase) {
		this.clase = clase;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}

	public String getAutorizacion_legal() {
		return autorizacion_legal;
	}

	public void setAutorizacion_legal(String autorizacion_legal) {
		this.autorizacion_legal = autorizacion_legal;
	}

	public List<Vehiculo> getVehiculos() {
		return vehiculos;
	}

	public void setVehiculos(List<Vehiculo> vehiculos) {
		this.vehiculos = vehiculos;
	}

	public List<Viaje_Pasajero> getReservas() {
		return reservas;
	}

	public void setReservas(List<Viaje_Pasajero> reservas) {
		this.reservas = reservas;
	}

	public Admin getAdmin() {
		return admin;
	}

	public void setAdmin(Admin admin) {
		this.admin = admin;
	}
}
