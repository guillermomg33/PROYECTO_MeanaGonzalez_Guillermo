/**
* Clase SesionServicio.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.guillermo.entidades.Credenciales;
import com.guillermo.entidades.Empleado;
import com.guillermo.entidades.Sesion;
import com.guillermo.enums.Perfil;
import com.guillermo.repositorios.CredencialesRepository;

@Service
public class SesionServicio {
	// Login y logout
	// Como Spring crea un único SesionServicio, la sesión actual es la misma en toda la aplicación

	@Autowired
	private CredencialesRepository credencialesRepository;

	// @Value lee el valor de application.properties
	@Value("${user-admin}")
	private String usuarioAdmin;

	@Value("${pass-admin}")
	private String passwordAdmin;

	private Sesion sesionActual = new Sesion("", "", Perfil.INVITADO);

	/**
	 * Comprueba el usuario y la contraseña e inicia la sesión
	 * Devuelve true si son correctos y false si no
	 */
	public boolean login(String usuario, String password) {
		// Un usuario autenticado no puede volver a hacer login sin cerrar antes su sesión
		if (sesionActual.getPerfil() != Perfil.INVITADO) {
			throw new IllegalStateException("ya hay una sesión iniciada, ciérrela antes de volver a entrar.");
		}
		if (usuario.isEmpty() || password.isEmpty()) {
			throw new IllegalArgumentException("no ha escrito el usuario o la contraseña, inténtelo de nuevo.");
		}

		// Primero el Admin, cuyas credenciales están en application.properties
		if (usuario.equals(usuarioAdmin) && password.equals(passwordAdmin)) {
			sesionActual = new Sesion(usuario, "Administrador", Perfil.ADMIN);
			return true;
		}

		// Si no es el Admin, buscamos sus credenciales en la BD
		// La BD compara textos sin distinguir mayúsculas ("LAURA" = "laura"),
		// así que volvemos a comparar con equals, que sí las distingue
		Credenciales credenciales = credencialesRepository.findByUsuarioAndPassword(usuario, password);
		if (credenciales == null || !credenciales.getUsuario().equals(usuario)
				|| !credenciales.getPassword().equals(password)) {
			return false;
		}
		// Las credenciales traen su empleado, del que sacamos el nombre completo
		Empleado empleado = credenciales.getEmpleado();
		sesionActual = new Sesion(usuario, empleado.getNombre() + " " + empleado.getApellidos(),
				credenciales.getPerfil());
		return true;
	}

	/**
	 * Cierra la sesión y el usuario vuelve a ser Invitado
	 */
	public void logout() {
		sesionActual = new Sesion("", "", Perfil.INVITADO);
	}

	public Sesion getSesionActual() {
		return sesionActual;
	}
}
