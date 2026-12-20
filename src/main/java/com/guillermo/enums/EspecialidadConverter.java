/**
* Clase EspecialidadConverter.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class EspecialidadConverter implements AttributeConverter<Especialidad, Integer> {
	// Traduce una Especialidad a su id al guardarla en la BD, y el id a Especialidad al leerla
	// Así en la BD se guarda 1, 2, 3... (ids de la tabla especialidad) y en Java usamos el enum

	@Override
	public Integer convertToDatabaseColumn(Especialidad especialidad) {
		return especialidad.getId();
	}

	@Override
	public Especialidad convertToEntityAttribute(Integer id) {
		return Especialidad.desdeId(id);
	}
}
