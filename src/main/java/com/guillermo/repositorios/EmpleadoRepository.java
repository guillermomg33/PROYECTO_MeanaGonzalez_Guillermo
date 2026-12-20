/**
* Interfaz EmpleadoRepository.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.guillermo.entidades.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
	// Al heredar de JpaRepository ya tenemos save, findById, findAll, delete...
	// sin escribir ninguna consulta: Spring Data genera la implementación sola

	// Spring Data crea la consulta a partir del nombre del método:
	// "existsByNifNie" -> ¿existe algún empleado con ese nifNie?
	boolean existsByNifNie(String nifNie);
}
