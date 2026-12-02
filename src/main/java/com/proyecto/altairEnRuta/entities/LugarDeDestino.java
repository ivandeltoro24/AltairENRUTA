package com.proyecto.altairEnRuta.entities;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "LugarDeDestino", schema = "altairEnRuta")
public class LugarDeDestino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lugarDeDestino")private Integer id_lugarDeDestino;
    
    @Column(name = "nombre", nullable = false, length = 100)private String nombre;
    @Column(name = "direccion", length = 150)private String direccion;
    @Column(name = "ciudad", length = 100)private String ciudad;
    @Column(name = "provincia", length = 100)private String provincia;
    @Column(name = "pais", length = 70)private String pais;
    @OneToMany(mappedBy = "lugarDeDestino")private List<Viaje> viajes;

    public LugarDeDestino() {

    }

	public Integer getId_lugarDeDestino() {
		return id_lugarDeDestino;
	}

	public void setId_lugarDeDestino(Integer id_lugarDeDestino) {
		this.id_lugarDeDestino = id_lugarDeDestino;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public List<Viaje> getViajes() {
		return viajes;
	}

	public void setViajes(List<Viaje> viajes) {
		this.viajes = viajes;
	}
}