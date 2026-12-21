/**
* Clase EmpleadoServicio.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.guillermo.entidades.Cirujano;
import com.guillermo.entidades.Credenciales;
import com.guillermo.entidades.Empleado;
import com.guillermo.entidades.Enfermeria;
import com.guillermo.entidades.Secretariado;
import com.guillermo.enums.Perfil;
import com.guillermo.repositorios.CredencialesRepository;
import com.guillermo.repositorios.EmpleadoRepository;

@Service
public class EmpleadoServicio {
	// Alta de empleados (CU2) y ficha del cirujano (CU6)
	// @Service: Spring crea un único EmpleadoServicio y lo inyecta donde se necesite
	// @Autowired: Spring nos pasa los repositorios ya creados, no hacemos new

	@Autowired
	private EmpleadoRepository empleadoRepository;

	@Autowired
	private CredencialesRepository credencialesRepository;

	/**
	 * Valida los datos y registra al empleado con sus credenciales
	 * Si algo no es válido lanza IllegalArgumentException con el motivo, y no se guarda nada
	 * @Transactional: se guarda todo o nada. Si falla cualquier INSERT, Spring hace rollback
	 */
	@Transactional
	public void registrarEmpleado(Empleado empleado, String usuario, String password) {
		// Aunque la ventana ya compruebe los datos, los volvemos a comprobar todo aquí antes de guardar
		// El servicio no puede fiarse de quien le llame: es el último filtro antes de la BD
		Validador.comprobarObligatorio(empleado.getNombre(), "el nombre");
		Validador.comprobarObligatorio(empleado.getApellidos(), "los apellidos");
		Validador.comprobarTelefono(empleado.getTelefono());
		Validador.comprobarEmail(empleado.getEmail());
		comprobarNif(empleado.getNifNie());
		Validador.comprobarObligatorio(empleado.getDireccion(), "la dirección");

		// Datos de su puesto
		if (empleado instanceof Secretariado secretariado && secretariado.getAniosExperiencia() < 0) {
			throw new IllegalArgumentException("los años de experiencia no pueden ser negativos.");
		}
		if (empleado instanceof Cirujano cirujano && cirujano.getEspecialidades().isEmpty()) {
			throw new IllegalArgumentException("un cirujano tiene que tener al menos una especialidad.");
		}

		comprobarUsuario(usuario);
		comprobarPassword(password);

		// La relación es bidireccional, así que se enlaza en los dos sentidos
		Credenciales credenciales = new Credenciales(usuario, password, perfilDe(empleado));
		credenciales.setEmpleado(empleado);
		empleado.setCredenciales(credenciales);

		// Un save guarda el empleado, la fila de su tipo, sus especialidades y,
		// por el cascade, también sus credenciales
		empleadoRepository.save(empleado);
	}

	/**
	 * Formato correcto y que no lo tenga ya otro empleado
	 */
	public void comprobarNif(String nifNie) {
		Validador.comprobarNifNie(nifNie);
		if (empleadoRepository.existsByNifNie(nifNie)) {
			throw new IllegalArgumentException("ya hay un empleado con ese NIF/NIE.");
		}
	}

	public void comprobarUsuario(String usuario) {
		comprobarCredencial(usuario, "el usuario");
		if (credencialesRepository.existsById(usuario)) {
			throw new IllegalArgumentException("el nombre de usuario '" + usuario + "' ya existe.");
		}
	}

	public void comprobarPassword(String password) {
		comprobarCredencial(password, "la contraseña");
	}

	/**
	 * Devuelve la ficha del cirujano con ese usuario, o null si no es cirujano
	 */
	public Cirujano verFichaCirujano(String usuario) {
		// Las credenciales traen su empleado, ya con su tipo real (Cirujano, Enfermeria...)
		Credenciales credenciales = credencialesRepository.findById(usuario).orElse(null);
		if (credenciales != null && credenciales.getEmpleado() instanceof Cirujano cirujano) {
			return cirujano;
		}
		return null;
	}

	// Usuario y contraseña: sin espacios y como mucho 30 caracteres (lo que cabe en la BD)
	private void comprobarCredencial(String texto, String campo) {
		if (Validador.estaVacio(texto) || texto.contains(" ")) {
			throw new IllegalArgumentException(campo + " no puede estar en blanco ni tener espacios.");
		}
		if (texto.length() > 30) {
			throw new IllegalArgumentException(campo + " no puede tener más de 30 caracteres.");
		}
	}

	// Cada tipo de empleado tiene su perfil de acceso
	private Perfil perfilDe(Empleado empleado) {
		if (empleado instanceof Secretariado) {
			return Perfil.SECRETARIADO;
		} else if (empleado instanceof Enfermeria) {
			return Perfil.ENFERMERIA;
		}
		return Perfil.CIRUGIA;
	}
}
