/**
* Clase Cirujano.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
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
	private Set<Especialidad> especialidades;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Cirujano() {
	}

	public Cirujano(Long id, String nombre, String apellidos, String telefono, String email, String nifNie, String direccion, Set<Especialidad> especialidades) {
		super(id, nombre, apellidos, telefono, email, nifNie, direccion);
		this.especialidades = especialidades;
	}

	public Set<Especialidad> getEspecialidades() {
		return especialidades;
	}

	public void setEspecialidades(Set<Especialidad> especialidades) {
		this.especialidades = especialidades;
	}
}
