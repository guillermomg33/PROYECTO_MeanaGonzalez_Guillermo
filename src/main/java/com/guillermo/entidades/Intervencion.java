/**
* Clase Intervencion.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

// Su tabla se une a cita por id_cita (clave primaria y ajena a la vez)
@Entity
@Table(name = "intervencion")
@PrimaryKeyJoinColumn(name = "id_cita")
public class Intervencion extends Cita {
	// Hereda de Cita igual que Revision, pero añade la duración y los cirujanos
	private int duracionMinutos;

	// Relación Intervencion - Cirujano (n - m)
	// En una intervención participan entre 1 y 2 cirujanos/as
	// Ese mínimo y máximo se valida en la capa de servicio, no aquí
	// La relación n - m se guarda en la tabla intermedia intervencion_cirujano
	@ManyToMany
	@JoinTable(name = "intervencion_cirujano",
			joinColumns = @JoinColumn(name = "id_cita"),
			inverseJoinColumns = @JoinColumn(name = "id_cirujano"))
	private Set<Cirujano> cirujanos;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Intervencion() {
	}

	public Intervencion(Long id, LocalDateTime fechaHora, int duracionMinutos, String anotacion, Enfermeria enfermero) {
		super(id, fechaHora, anotacion, enfermero);
		this.duracionMinutos = duracionMinutos;
		this.cirujanos = new LinkedHashSet<>();
	}

	public int getDuracionMinutos() {
		return duracionMinutos;
	}

	public void setDuracionMinutos(int duracionMinutos) {
		this.duracionMinutos = duracionMinutos;
	}

	public Set<Cirujano> getCirujanos() {
		return cirujanos;
	}

	public void setCirujanos(Set<Cirujano> cirujanos) {
		this.cirujanos = cirujanos;
	}
}
