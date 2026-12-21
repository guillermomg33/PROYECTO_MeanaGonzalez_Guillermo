/**
* Clase Enfermeria.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.entidades;

import com.guillermo.enums.Categoria;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

// Su tabla se une a empleado por id_empleado (clave primaria y ajena a la vez)
@Entity
@Table(name = "enfermeria")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Enfermeria extends Empleado {
	// STRING: se guarda el nombre del enum ('A', 'B', 'C') y no su posición
	@Enumerated(EnumType.STRING)
	private Categoria categoria;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Enfermeria() {
	}

	public Enfermeria(Long id, String nombre, String apellidos, String telefono, String email, String nifNie, String direccion, Categoria categoria) {
		super(id, nombre, apellidos, telefono, email, nifNie, direccion);
		this.categoria = categoria;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
}
