/**
* Clase Historial.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "historial")
public class Historial {
	// Clave primaria autoincremental (AUTO_INCREMENT en la BD)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long numHistoria;
	private String descripcion;
	// Paciente dueño del historial. La clave ajena (id_paciente) está en esta tabla,
	// así que la relación 1 - 1 se configura aquí y en Paciente solo se indica mappedBy
	@OneToOne
	@JoinColumn(name = "id_paciente")
	private Paciente paciente;

	// Relación Historial - Alergias (n - m)
	// Un historial puede tener 0, 1 o muchas alergias
	// Y una misma alergia (es un catálogo) puede estar en muchos historiales
	// OJO: el historial se guarda en la BD, pero las alergias no: van en ficheros .dat
	// Qué alergias tiene cada historial también va en fichero (historiales/historial_<num>.dat)
	// @Transient: este atributo no se guarda en la BD
	@Transient
	private Set<Alergia> listaAlergias;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	// Las alergias no vienen de la BD, así que dejamos la lista creada (vacía)
	protected Historial() {
		this.listaAlergias = new LinkedHashSet<>();
	}

	public Historial(Long numHistoria, String descripcion) {
		this.numHistoria = numHistoria;
		this.descripcion = descripcion;
		this.listaAlergias = new LinkedHashSet<>();
	}

	public Long getNumHistoria() {
		return numHistoria;
	}

	public void setNumHistoria(Long numHistoria) {
		this.numHistoria = numHistoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public Set<Alergia> getListaAlergias() {
		return listaAlergias;
	}

	public void setListaAlergias(Set<Alergia> listaAlergias) {
		this.listaAlergias = listaAlergias;
	}
}
