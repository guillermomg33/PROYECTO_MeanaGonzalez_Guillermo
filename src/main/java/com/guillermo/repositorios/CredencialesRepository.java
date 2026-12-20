/**
* Interfaz CredencialesRepository.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.guillermo.entidades.Credenciales;

@Repository
public interface CredencialesRepository extends JpaRepository<Credenciales, String> {
	// La clave primaria de Credenciales es el usuario (String), por eso el segundo tipo es String
	// Así findById(usuario) y existsById(usuario) buscan directamente por nombre de usuario

	// Credenciales con ese usuario y esa contraseña, o null si no hay ninguna
	Credenciales findByUsuarioAndPassword(String usuario, String password);
}
