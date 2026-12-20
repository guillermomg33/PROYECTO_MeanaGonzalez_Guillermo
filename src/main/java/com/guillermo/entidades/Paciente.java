/**
* Clase Paciente.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "paciente")
public class Paciente {
	// Clave primaria autoincremental (AUTO_INCREMENT en la BD)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private LocalDate fechaNac;
	private String telefono;
	private String email;
	private String direccion;
	private String nifNie;

	// Relación Paciente - Tratamiento (1 - n)
	// El 'n' lo codificamos con una colección. Usamos Set para evitar duplicados
	// La clave ajena id_paciente ya la guarda Tratamiento (idpaciente),
	// así que desde aquí la lista es solo de lectura
	@OneToMany
	@JoinColumn(name = "id_paciente", insertable = false, updatable = false)
	private Set<Tratamiento> listaTratamientos;

	// Relación Paciente - Historial (1 - 1)
	// Un paciente tiene un único historial
	// mappedBy: la clave ajena (id_paciente) está en la tabla historial
	// cascade: al guardar o borrar el paciente, se guarda o borra también su historial
	@OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
	private Historial historial;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Paciente() {
	}

	public Paciente(Long id, String nombre, LocalDate fechaNac, String telefono, String email, String direccion, String nifNie, Historial historial) {
		this.id = id;
		this.nombre = nombre;
		this.fechaNac = fechaNac;
		this.telefono = telefono;
		this.email = email;
		this.direccion = direccion;
		this.nifNie = nifNie;
		this.listaTratamientos = new LinkedHashSet<>();
		this.historial = historial;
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

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNifNie() {
		return nifNie;
	}

	public void setNifNie(String nifNie) {
		this.nifNie = nifNie;
	}

	public Set<Tratamiento> getListaTratamientos() {
		return listaTratamientos;
	}

	public void setListaTratamientos(Set<Tratamiento> listaTratamientos) {
		this.listaTratamientos = listaTratamientos;
	}

	public Historial getHistorial() {
		return historial;
	}

	public void setHistorial(Historial historial) {
		this.historial = historial;
	}
}
