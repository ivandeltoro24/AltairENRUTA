package com.proyecto.altairEnRuta.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "Viaje", schema = "altairEnRuta")
public class Viaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_viaje")private Integer id_viaje;

    @Column(name = "km", nullable = false)private Double km;
    @Column(name = "precio", nullable = false)private Double precio;
    @Column(name = "horaDeSalida", nullable = false)private LocalTime horaDeSalida;
    @Column(name = "horaDeLlegada", nullable = false)private LocalTime horaDeLlegada;
    @Column(name = "fechaDeSalida", nullable = false)private LocalDate fechaDeSalida;
    @ManyToOne
    @JoinColumn(name = "id_vehiculo", nullable = false)private Vehiculo vehiculo;
    @ManyToOne
    @JoinColumn(name = "id_lugarDeSalida", nullable = false)private LugarDeSalida lugarDeSalida;
    @ManyToOne
    @JoinColumn(name = "id_lugarDeDestino", nullable = false)private LugarDeDestino lugarDeDestino;
    @OneToMany(mappedBy = "viaje")private List<Viaje_Pasajero> pasajeros;

    public Viaje() {

    }

	public Integer getId_viaje() {
		return id_viaje;
	}

	public void setId_viaje(Integer id_viaje) {
		this.id_viaje = id_viaje;
	}

	public Double getKm() {
		return km;
	}

	public void setKm(Double km) {
		this.km = km;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public LocalTime getHoraDeSalida() {
		return horaDeSalida;
	}

	public void setHoraDeSalida(LocalTime horaDeSalida) {
		this.horaDeSalida = horaDeSalida;
	}

	public LocalTime getHoraDeLlegada() {
		return horaDeLlegada;
	}

	public void setHoraDeLlegada(LocalTime horaDeLlegada) {
		this.horaDeLlegada = horaDeLlegada;
	}

	public LocalDate getFechaDeSalida() {
		return fechaDeSalida;
	}

	public void setFechaDeSalida(LocalDate fechaDeSalida) {
		this.fechaDeSalida = fechaDeSalida;
	}

	public Vehiculo getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(Vehiculo vehiculo) {
		this.vehiculo = vehiculo;
	}

	public LugarDeSalida getLugarDeSalida() {
		return lugarDeSalida;
	}

	public void setLugarDeSalida(LugarDeSalida lugarDeSalida) {
		this.lugarDeSalida = lugarDeSalida;
	}

	public LugarDeDestino getLugarDeDestino() {
		return lugarDeDestino;
	}

	public void setLugarDeDestino(LugarDeDestino lugarDeDestino) {
		this.lugarDeDestino = lugarDeDestino;
	}

	public List<Viaje_Pasajero> getPasajeros() {
		return pasajeros;
	}

	public void setPasajeros(List<Viaje_Pasajero> pasajeros) {
		this.pasajeros = pasajeros;
	}
}