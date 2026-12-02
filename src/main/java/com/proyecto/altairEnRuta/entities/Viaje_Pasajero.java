package com.proyecto.altairEnRuta.entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "Viaje_Pasajero", schema = "altairEnRuta")
public class Viaje_Pasajero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_viajePasajero")private Integer id_viajePasajero;

    @ManyToOne
    @JoinColumn(name = "id_viaje", nullable = false)private Viaje viaje;
    @ManyToOne
    @JoinColumn(name = "id_pasajero", nullable = false)private Usuario pasajero;
    @Column(name = "fecha_reserva", nullable = false)private LocalDateTime fecha_reserva;

    public Viaje_Pasajero() {

    }

	public Integer getId_viajePasajero() {
		return id_viajePasajero;
	}

	public void setId_viajePasajero(Integer id_viajePasajero) {
		this.id_viajePasajero = id_viajePasajero;
	}

	public Viaje getViaje() {
		return viaje;
	}

	public void setViaje(Viaje viaje) {
		this.viaje = viaje;
	}

	public Usuario getPasajero() {
		return pasajero;
	}

	public void setPasajero(Usuario pasajero) {
		this.pasajero = pasajero;
	}

	public LocalDateTime getFecha_reserva() {
		return fecha_reserva;
	}

	public void setFecha_reserva(LocalDateTime fecha_reserva) {
		this.fecha_reserva = fecha_reserva;
	}
}