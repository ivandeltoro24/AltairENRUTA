package com.proyecto.altairEnRuta.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Admin", schema = "altairEnRuta")
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_admin")private Integer id_admin;

    @Column(name = "esAdmin", nullable = false)private boolean esAdmin;
    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)private Usuario usuario;

    public Admin() {

    }

	public Integer getId_admin() {
		return id_admin;
	}

	public void setId_admin(Integer id_admin) {
		this.id_admin = id_admin;
	}

	public boolean isEsAdmin() {
		return esAdmin;
	}

	public void setEsAdmin(boolean esAdmin) {
		this.esAdmin = esAdmin;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
}