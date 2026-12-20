/**
* Clase PROYECTOApplication.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import com.guillermo.config.StageManager;
import com.guillermo.vista.FxmlView;

import javafx.application.Application;
import javafx.stage.Stage;

@SpringBootApplication
public class PROYECTOApplication extends Application {
	// Une Spring Boot y JavaFX: JavaFX controla la ventana y Spring crea y conecta los objetos
	// @SpringBootApplication busca los componentes (servicios, controladores...) en com.guillermo y sus subpaquetes

	// Contexto de Spring: el "almacén" con todos los objetos (beans) que gestiona Spring
	protected ConfigurableApplicationContext springContext;
	protected StageManager stageManager;

	@Override
	public void init() throws Exception {
		// JavaFX llama a init() antes de abrir la ventana, así que aquí arrancamos Spring
		springContext = springBootApplicationContext();
	}

	public static void main(final String[] args) {
		Application.launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// Spring crea el StageManager con la ventana principal que nos da JavaFX
		stageManager = springContext.getBean(StageManager.class, primaryStage);
		displayInitialScene();
	}

	// Primera vista que se muestra al arrancar
	protected void displayInitialScene() {
		stageManager.switchScene(FxmlView.LOGIN);
	}

	private ConfigurableApplicationContext springBootApplicationContext() {
		SpringApplicationBuilder builder = new SpringApplicationBuilder(PROYECTOApplication.class);
		String[] args = getParameters().getRaw().stream().toArray(String[]::new);
		return builder.run(args);
	}
}
