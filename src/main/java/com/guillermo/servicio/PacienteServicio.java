/**
* Clase PacienteServicio.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.servicio;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.guillermo.dao.AlergiaDAO;
import com.guillermo.dao.HistorialAlergiaDAO;
import com.guillermo.entidades.Alergia;
import com.guillermo.entidades.Historial;
import com.guillermo.entidades.Paciente;
import com.guillermo.repositorios.PacienteRepository;

@Service
public class PacienteServicio {
	// Crear, modificar y buscar pacientes (CU4)
	// El paciente y su historial van a la BD, y las alergias del historial a ficheros

	@Autowired
	private PacienteRepository pacienteRepository;

	@Autowired
	private HistorialAlergiaDAO historialAlergiaDAO;

	@Autowired
	private AlergiaDAO alergiaDAO;

	// @Transactional: por defecto Spring solo hace rollback con excepciones no comprobadas
	// rollbackFor = IOException.class hace que también lo haga si falla el fichero de alergias
	@Transactional(rollbackFor = IOException.class)
	public void crearPaciente(Paciente paciente) throws IOException {
		// Un paciente nuevo no tiene id todavía, así que no hay que excluir a nadie (0)
		validar(paciente, 0);
		guardar(paciente);
	}

	@Transactional(rollbackFor = IOException.class)
	public void modificarPaciente(Paciente paciente) throws IOException {
		// Al comprobar el NIF excluimos al propio paciente, que ya lo tiene
		validar(paciente, paciente.getId());
		guardar(paciente);
	}

	/**
	 * Devuelve el paciente con ese id, con su historial y sus alergias
	 * Si no existe devuelve null
	 */
	public Paciente buscarPaciente(long id) throws IOException {
		Paciente paciente = pacienteRepository.findById(id).orElse(null);
		if (paciente != null) {
			cargarAlergias(paciente.getHistorial());
		}
		return paciente;
	}

	/**
	 * Busca pacientes por los campos rellenados (si todos están vacíos, devuelve todos)
	 */
	public List<Paciente> buscarPacientes(String nombre, String telefono, String email, String nifNie)
			throws IOException {
		List<Paciente> pacientes = pacienteRepository.buscar(limpiar(nombre), limpiar(telefono),
				limpiar(email), limpiar(nifNie));
		for (Paciente paciente : pacientes) {
			cargarAlergias(paciente.getHistorial());
		}
		return pacientes;
	}

	/**
	 * Formato correcto y que no lo tenga ya otro paciente
	 * idExcluido es el propio paciente al modificarlo (0 si es nuevo), que ya tiene ese NIF
	 */
	public void comprobarNif(String nifNie, long idExcluido) {
		Validador.comprobarNifNie(nifNie);
		if (pacienteRepository.existsByNifNieAndIdNot(nifNie, idExcluido)) {
			throw new IllegalArgumentException("ya hay un paciente con ese NIF/NIE.");
		}
	}

	/**
	 * El email es opcional, pero si lo han escrito tiene que ser válido
	 */
	public void comprobarEmail(String email) {
		if (!Validador.estaVacio(email)) {
			Validador.comprobarEmail(email);
		}
	}

	public void comprobarFechaNac(LocalDate fechaNac) {
		if (fechaNac.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("la fecha de nacimiento no puede ser futura.");
		}
	}

	// Aunque la ventana ya compruebe los datos, los volvemos a comprobar todo aquí antes de guardar
	// El servicio no puede fiarse de quien le llame: es el último filtro antes de la BD
	private void validar(Paciente paciente, long idExcluido) {
		Validador.comprobarObligatorio(paciente.getNombre(), "el nombre");
		comprobarFechaNac(paciente.getFechaNac());
		Validador.comprobarTelefono(paciente.getTelefono());
		comprobarEmail(paciente.getEmail());
		comprobarNif(paciente.getNifNie(), idExcluido);
	}

	/**
	 * Guarda el paciente (y por el cascade su historial) en la BD, y sus alergias en su fichero
	 * Si falla el fichero, la transacción se deshace: nunca queda un paciente sin su fichero
	 */
	private void guardar(Paciente paciente) throws IOException {
		// La relación es bidireccional, así que el historial también tiene que conocer a su paciente
		paciente.getHistorial().setPaciente(paciente);
		// save sirve para los dos casos: si el paciente no tiene id hace INSERT, y si lo tiene, UPDATE
		pacienteRepository.save(paciente);
		historialAlergiaDAO.guardar(paciente.getHistorial());
	}

	// Lee del fichero los ids de las alergias y carga cada alergia desde su .dat
	private void cargarAlergias(Historial historial) throws IOException {
		for (long idAlergia : historialAlergiaDAO.leer(historial.getNumHistoria())) {
			Alergia alergia = alergiaDAO.buscarPorId(idAlergia);
			// Si el fichero de esa alergia ya no existe, simplemente no se muestra
			if (alergia != null) {
				historial.getAlergias().add(alergia);
			}
		}
	}

	// Un filtro sin rellenar se pasa como texto vacío, y así la consulta lo ignora
	private String limpiar(String texto) {
		return texto == null ? "" : texto.trim();
	}
}
