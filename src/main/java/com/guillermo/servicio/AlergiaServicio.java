/**
* Clase AlergiaServicio.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.servicio;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.guillermo.dao.AlergiaDAO;
import com.guillermo.entidades.Alergia;
import com.guillermo.entidades.Medicamento;

@Service
public class AlergiaServicio {
	// Aquí gestionamos Alergias y Medicamentos
	// Lo hacemos aparte, ya que deben ser tratados con .dat
	@Autowired
	private AlergiaDAO alergiaDAO;

	public List<Alergia> listarAlergias() throws IOException {
		return alergiaDAO.listar();
	}

	/**
	 * Crea una alergia nueva junto con su medicamento y la guarda
	 * Alergia y medicamento comparten el mismo ID (relación 1 - 1)
	 */
	public Alergia crearAlergia(String nombreAlergia, String nombreMedicamento,
			String principioActivo, double dosisMaxima) throws IOException {
		long id = alergiaDAO.siguienteId();
		Medicamento medicamento = new Medicamento(id, nombreMedicamento, principioActivo, dosisMaxima);
		Alergia alergia = new Alergia(id, nombreAlergia, medicamento);
		guardarAlergia(alergia);
		return alergia;
	}

	/**
	 * Devuelve la alergia con ese ID, o null si no existe
	 */
	public Alergia buscarAlergia(long id) throws IOException {
		return alergiaDAO.buscarPorId(id);
	}

	/**
	 * Valida la alergia y la guarda en su .dat
	 * Sirve tanto para una alergia nueva como para una editada
	 */
	public void guardarAlergia(Alergia alergia) throws IOException {
		validar(alergia);
		alergiaDAO.guardar(alergia);
	}

	private void validar(Alergia alergia) {
		Medicamento medicamento = alergia.getMedicamento();
		if (Validador.estaVacio(alergia.getNombre()) || Validador.estaVacio(medicamento.getNombre())
				|| Validador.estaVacio(medicamento.getPrincipioActivo())) {
			throw new IllegalArgumentException("todos los campos son obligatorios.");
		}
		if (medicamento.getDosisMax() <= 0) {
			throw new IllegalArgumentException("la dosis máxima tiene que ser mayor que 0.");
		}
	}
}
