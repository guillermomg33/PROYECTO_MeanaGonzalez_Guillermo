/**
* Clase Cirujano.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import com.guillermo.enums.Especialidad;
import com.guillermo.enums.EspecialidadConverter;

import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

// Su tabla se une a empleado por id_empleado (clave primaria y ajena a la vez)
@Entity
@Table(name = "cirujano")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Cirujano extends Empleado {
	// Las especialidades no son una entidad sino valores del enum,
	// guardados en la tabla intermedia cirujano_especialidad (id_cirujano, id_especialidad)
	// El converter traduce cada Especialidad a su id y al revés
	// EAGER: se cargan siempre junto al cirujano, para poder mostrarlas en su ficha
	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "cirujano_especialidad", joinColumns = @JoinColumn(name = "id_cirujano"))
	@Column(name = "id_especialidad")
	@Convert(converter = EspecialidadConverter.class)
	// Ordenadas por su id, como en la tabla especialidad
	@OrderBy
	private Set<Especialidad> especialidad;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Cirujano() {
	}

	public Cirujano(Long id, String nombre, String apellidos, String telefono, String email, String nifNie, String direccion, Set<Especialidad> especialidad) {
		super(id, nombre, apellidos, telefono, email, nifNie, direccion);
		this.especialidad = especialidad;
	}

	public Set<Especialidad> getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(Set<Especialidad> especialidad) {
		this.especialidad = especialidad;
	}
}
