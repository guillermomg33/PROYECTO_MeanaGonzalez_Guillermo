/**
* Interfaz PacienteRepository.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.guillermo.entidades.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

	// ¿Hay otro paciente (con distinto id) que ya tenga ese NIF/NIE?
	boolean existsByNifNieAndIdNot(String nifNie, Long id);

	/**
	 * Busca pacientes filtrando solo por los campos que no estén vacíos ('')
	 * Busca coincidencias parciales: "gar" encuentra a "García"
	 * Es JPQL: se consulta sobre las clases y atributos de Java, no sobre las tablas
	 * JOIN FETCH trae el historial en la misma consulta, en vez de una consulta más por paciente
	 */
	@Query("SELECT p FROM Paciente p JOIN FETCH p.historial "
			+ "WHERE (:nombre = '' OR p.nombre LIKE %:nombre%) "
			+ "AND (:telefono = '' OR p.telefono LIKE %:telefono%) "
			+ "AND (:email = '' OR p.email LIKE %:email%) "
			+ "AND (:nifNie = '' OR p.nifNie LIKE %:nifNie%) "
			+ "ORDER BY p.nombre")
	List<Paciente> buscar(String nombre, String telefono, String email, String nifNie);
}
