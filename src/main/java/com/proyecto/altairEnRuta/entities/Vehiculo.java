package com.proyecto.altairEnRuta.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "Vehiculo", schema = "altairEnRuta", uniqueConstraints = {@UniqueConstraint(name = "uk_matricula", columnNames = "matricula")})
public class Vehiculo {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vehiculo")private Integer id_vehiculo;
	
	@Column(name = "tipoVehiculo", nullable = false, length = 30)private String tipoVehiculo;
    @Column(name = "marca", nullable = false, length = 40)private String marca;
    @Column(name = "modelo", nullable = false, length = 100)private String modelo;
    @Column(name = "color", nullable = false, length = 30)private String color;
    @Column(name = "plazasDisponibles", nullable = false)private Integer plazasDisponibles;
    @Column(name = "matricula", unique = true, nullable = false, length = 15)private String matricula;
    @ManyToOne
    @JoinColumn(name = "id_conductor", nullable = false)private Usuario conductor;
    @OneToMany(mappedBy = "vehiculo")private List<Viaje> viajes;

    public Vehiculo() {
    	
    }

	public Integer getId_vehiculo() {
		return id_vehiculo;
	}

	public void setId_vehiculo(Integer id_vehiculo) {
		this.id_vehiculo = id_vehiculo;
	}

	public String getTipoVehiculo() {
		return tipoVehiculo;
	}

	public void setTipoVehiculo(String tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Integer getPlazasDisponibles() {
		return plazasDisponibles;
	}

	public void setPlazasDisponibles(Integer plazasDisponibles) {
		this.plazasDisponibles = plazasDisponibles;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public Usuario getConductor() {
		return conductor;
	}

	public void setConductor(Usuario conductor) {
		this.conductor = conductor;
	}

	public List<Viaje> getViajes() {
		return viajes;
	}

	public void setViajes(List<Viaje> viajes) {
		this.viajes = viajes;
	}
}
