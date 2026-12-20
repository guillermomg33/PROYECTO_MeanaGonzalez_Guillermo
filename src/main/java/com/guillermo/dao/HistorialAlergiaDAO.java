/**
* Clase HistorialAlergiaDAO.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 1.0
*/

package com.guillermo.dao;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.stereotype.Repository;

import com.guillermo.entidades.Alergia;
import com.guillermo.entidades.Historial;

// @Repository: Spring crea un único objeto de esta clase y lo inyecta en los servicios
// No usa la BD sino ficheros, pero sigue siendo la capa de acceso a datos
@Repository
public class HistorialAlergiaDAO {
	// Qué alergias tiene cada historial
	// No puede ir en la BD, porque nada de las alergias se guarda allí
	// Cada historial tiene su fichero historiales/historial_<num>.dat con los ids de sus alergias
	private static final Path RUTA_HISTORIALES = Path.of("historiales");

	/**
	 * Guarda los ids de las alergias del historial
	 */
	public void guardar(Historial historial) throws IOException {
		Set<Long> idsAlergias = new LinkedHashSet<>();
		for (Alergia alergia : historial.getListaAlergias()) {
			idsAlergias.add(alergia.getId());
		}
		// Si la carpeta no existe, la creamos
		Files.createDirectories(RUTA_HISTORIALES);
		try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(fichero(historial.getNumHistoria())))) {
			oos.writeObject(idsAlergias);
		}
	}

	/**
	 * Devuelve los ids de las alergias del historial (vacío si no tiene ninguna)
	 */
	@SuppressWarnings("unchecked")
	public Set<Long> leer(long numHistoria) throws IOException {
		Path fichero = fichero(numHistoria);
		if (!Files.exists(fichero)) {
			return new LinkedHashSet<>();
		}
		try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(fichero))) {
			return (Set<Long>) ois.readObject();
		} catch (ClassNotFoundException e) {
			throw new IOException("El fichero " + fichero + " no es válido.");
		}
	}

	private Path fichero(long numHistoria) {
		return RUTA_HISTORIALES.resolve("historial_" + numHistoria + ".dat");
	}
}
