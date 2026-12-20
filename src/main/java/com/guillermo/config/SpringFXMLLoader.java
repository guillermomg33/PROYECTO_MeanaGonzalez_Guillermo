/**
* Clase SpringFXMLLoader.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.config;

import java.io.IOException;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

@Component
public class SpringFXMLLoader {
	// Carga los ficheros FXML haciendo que sea Spring quien cree sus controladores
	// Así los controladores pueden recibir servicios con @Autowired

	private final ResourceBundle resourceBundle;
	private final ApplicationContext context;

	@Autowired
	public SpringFXMLLoader(ApplicationContext context, ResourceBundle resourceBundle) {
		this.resourceBundle = resourceBundle;
		this.context = context;
	}

	/**
	 * Carga el FXML indicado y devuelve su nodo raíz
	 */
	public Parent load(String fxmlPath) throws IOException {
		FXMLLoader loader = new FXMLLoader();
		loader.setControllerFactory(context::getBean); // Spring crea los controladores
		loader.setResources(resourceBundle);           // Textos del Bundle disponibles en el FXML
		loader.setLocation(getClass().getResource(fxmlPath));
		return loader.load();
	}
}
