/**
* Clase Revision.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

// Su tabla se une a cita por id_cita (clave primaria y ajena a la vez)
@Entity
@Table(name = "revision")
@PrimaryKeyJoinColumn(name = "id_cita")
public class Revision extends Cita {
	// Extiende de Cita, así que hereda id, fechaHora, anotacion y enfermero
	// No tiene atributos propios, solo sirve para diferenciarla de Intervencion

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Revision() {
	}

	public Revision(Long id, LocalDateTime fechaHora, String anotacion, Enfermeria enfermero) {
		super(id, fechaHora, anotacion, enfermero);
	}
}
