/**
* Clase AppJavaConfig.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.config;

import java.io.IOException;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import javafx.stage.Stage;

@Configuration
public class AppJavaConfig {
	// Clase de configuración: sus métodos @Bean crean objetos que Spring guarda y reparte donde se necesiten

	@Autowired
	SpringFXMLLoader springFXMLLoader;

	// Fichero Bundle.properties con los textos de la aplicación (títulos de las ventanas...)
	@Bean
	public ResourceBundle resourceBundle() {
		return ResourceBundle.getBundle("Bundle");
	}

	// @Lazy: el StageManager se crea cuando se pide, porque la ventana (Stage) no existe
	// hasta que JavaFX arranca, después de Spring
	@Bean
	@Lazy(value = true)
	public StageManager stageManager(Stage stage) throws IOException {
		return new StageManager(springFXMLLoader, stage);
	}
}
