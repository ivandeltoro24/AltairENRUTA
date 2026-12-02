
package com.proyecto.altairEnRuta.entities;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "LugarDeSalida", schema = "altairEnRuta")
public class LugarDeSalida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lugarDeSalida")private Integer id_lugarDeSalida;
    
    @Column(name = "nombre", nullable = false, length = 100)private String nombre;
    @Column(name = "direccion", length = 150)private String direccion;
    @Column(name = "ciudad", length = 100)private String ciudad;
    @Column(name = "provincia", length = 100)private String provincia;
    @Column(name = "pais", length = 70)private String pais;
    @OneToMany(mappedBy = "lugarDeSalida")private List<Viaje> viajes;

    public LugarDeSalida() {

    }

	public Integer getId_lugarDeSalida() {
		return id_lugarDeSalida;
	}

	public void setId_lugarDeSalida(Integer id_lugarDeSalida) {
		this.id_lugarDeSalida = id_lugarDeSalida;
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