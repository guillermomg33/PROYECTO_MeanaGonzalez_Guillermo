/**
* Clase Empleado.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.entidades;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

// @Entity: los objetos de esta clase se guardan en la BD, en la tabla indicada en @Table
// JOINED: cada subclase tiene su propia tabla (secretariado, enfermeria, cirujano),
// unida a empleado por el id, igual que en el script SQL
@Entity
@Table(name = "empleado")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Empleado {
	// Es abstracta, tiene que especificarse
	// Pueden ser Secretariado, Enfermeria o Cirujano,
	// pero no Empleado como tal

	// Clave primaria autoincremental (AUTO_INCREMENT en la BD)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	// El resto de atributos van a columnas con el mismo nombre en snake_case (nifNie -> nif_nie)
	// Spring Boot hace esa conversión solo, así que no hace falta poner @Column
	private String nombre;
	private String apellidos;
	private String telefono;
	private String email;
	private String nifNie;
	private String direccion;

	// Relación Empleado - Credenciales (1 - 1)
	// Se asignan después de crear el empleado, al registrarlo en el sistema
	// mappedBy: la clave ajena (id_empleado) está en la tabla credenciales
	// cascade: al guardar o borrar el empleado, se guardan o borran también sus credenciales
	@OneToOne(mappedBy = "empleado", cascade = CascadeType.ALL)
	private Credenciales credenciales;

	// Constructor vacío: JPA lo necesita para crear el objeto al leerlo de la BD
	protected Empleado() {
	}

	public Empleado(Long id, String nombre, String apellidos, String telefono,
			String email, String nifNie, String direccion) {
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
		this.email = email;
		this.nifNie = nifNie;
		this.direccion = direccion;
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

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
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

	public String getNifNie() {
		return nifNie;
	}

	public void setNifNie(String nifNie) {
		this.nifNie = nifNie;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Credenciales getCredenciales() {
		return credenciales;
	}

	public void setCredenciales(Credenciales credenciales) {
		this.credenciales = credenciales;
	}
}
