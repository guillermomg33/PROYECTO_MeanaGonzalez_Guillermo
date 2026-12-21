/**
* Clase Credenciales.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.entidades;

import com.guillermo.enums.Perfil;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "credenciales")
public class Credenciales {
	// Credenciales de acceso de un empleado
	// Relación Empleado - Credenciales (1 - 1): cada empleado tiene unas únicas credenciales
	// El perfil se guarda aquí para que el login sepa directamente qué sesión crear
	// El Admin no tiene Credenciales en la BD, las suyas están en application.properties
	// Clave primaria: el nombre de usuario (no es autoincremental)
	@Id
	private String usuario;
	private String password;
	// STRING: se guarda el nombre del perfil ('SECRETARIADO'...), como en el ENUM de la tabla
	@Enumerated(EnumType.STRING)
	private Perfil perfil;
	// Empleado dueño de las credenciales. La clave ajena (id_empleado) está en esta tabla,
	// así que la relación 1 - 1 se configura aquí y en Empleado solo se indica mappedBy
	@OneToOne
	@JoinColumn(name = "id_empleado")
	private Empleado empleado;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Credenciales() {
	}

	public Credenciales(String usuario, String password, Perfil perfil) {
		this.usuario = usuario;
		this.password = password;
		this.perfil = perfil;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Perfil getPerfil() {
		return perfil;
	}

	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}
}
