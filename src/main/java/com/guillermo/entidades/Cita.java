/**
* Clase Cita.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// JOINED: revision e intervencion tienen su propia tabla, unida a cita por el id
@Entity
@Table(name = "cita")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Cita {
	// Es abstracta ya que hay 2 tipos de citas
	// Revisiones e intervenciones
	// Clave primaria autoincremental (AUTO_INCREMENT en la BD)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDateTime fechaHora;
	private String anotacion;

	// Relación Cita - Enfermeria (n - 1)
	// En toda cita (revisión o intervención) hay siempre un/a enfermero/a,
	// que es quien escribe la anotación en el informe del tratamiento
	@ManyToOne
	@JoinColumn(name = "id_enfermero")
	private Enfermeria enfermero;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Cita() {
	}

	public Cita(Long id, LocalDateTime fechaHora, String anotacion, Enfermeria enfermero) {
		this.id = id;
		this.fechaHora = fechaHora;
		this.anotacion = anotacion;
		this.enfermero = enfermero;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getAnotacion() {
		return anotacion;
	}

	public void setAnotacion(String anotacion) {
		this.anotacion = anotacion;
	}

	public Enfermeria getEnfermero() {
		return enfermero;
	}

	public void setEnfermero(Enfermeria enfermero) {
		this.enfermero = enfermero;
	}
}
