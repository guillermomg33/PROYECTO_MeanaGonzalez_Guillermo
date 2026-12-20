/**
* Clase Secretariado.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

// Su tabla se une a empleado por id_empleado (clave primaria y ajena a la vez)
@Entity
@Table(name = "secretariado")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Secretariado extends Empleado {
	private int aniosExperiencia;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Secretariado() {
	}

	public Secretariado(Long id, String nombre, String apellidos, String telefono, String email, String nifNie, String direccion, int aniosExperiencia) {
		super(id, nombre, apellidos, telefono, email, nifNie, direccion);
		this.aniosExperiencia = aniosExperiencia;
	}

	public int getAniosExperiencia() {
		return aniosExperiencia;
	}

	public void setAniosExperiencia(int aniosExperiencia) {
		this.aniosExperiencia = aniosExperiencia;
	}
}
