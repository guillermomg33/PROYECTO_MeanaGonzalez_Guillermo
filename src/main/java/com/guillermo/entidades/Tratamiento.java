/**
* Clase Tratamiento.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tratamiento")
public class Tratamiento {
	// Clave primaria autoincremental (AUTO_INCREMENT en la BD)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	// El nombre de la columna no coincide con el del atributo, así que lo indicamos
	@Column(name = "fecha_inicio")
	private LocalDate fechaini;
	private boolean consentimiento;

	// Relación Paciente - Tratamiento (1 - n), composición
	// Los tratamientos son de un solo paciente: si se borra el paciente, se borran sus tratamientos
	// Carga ligera: guardamos solo el id del paciente, que es lo mínimo para asociarlos
	// (con carga pesada guardaríamos el objeto Paciente entero, pero aquí no nos hace falta)
	@Column(name = "id_paciente")
	private Long idpaciente;

	// Relación Tratamiento - Cita (1 - n), composición
	// Un tratamiento puede tener muchas citas
	// Cita no guarda su tratamiento, así que la clave ajena (id_tratamiento) se indica aquí
	// nullable = false: cada cita se inserta ya con su tratamiento
	@OneToMany
	@JoinColumn(name = "id_tratamiento", nullable = false)
	private Set<Cita> listaCitas;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Tratamiento() {
	}

	public Tratamiento(Long id, String nombre, LocalDate fechaini, boolean consentimiento, Long idpaciente) {
		this.id = id;
		this.nombre = nombre;
		this.fechaini = fechaini;
		this.consentimiento = consentimiento;
		this.idpaciente = idpaciente;
		this.listaCitas = new LinkedHashSet<>();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaini() {
		return fechaini;
	}

	public void setFechaini(LocalDate fechaini) {
		this.fechaini = fechaini;
	}

	public boolean isConsentimiento() {
		return consentimiento;
	}

	public void setConsentimiento(boolean consentimiento) {
		this.consentimiento = consentimiento;
	}

	public Long getIdpaciente() {
		return idpaciente;
	}

	public void setIdpaciente(Long idpaciente) {
		this.idpaciente = idpaciente;
	}

	public Set<Cita> getListaCitas() {
		return listaCitas;
	}

	public void setListaCitas(Set<Cita> listaCitas) {
		this.listaCitas = listaCitas;
	}
}
