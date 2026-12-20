/**
* Clase StageManager.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.config;

import static org.slf4j.LoggerFactory.getLogger;

import java.util.Objects;

import org.slf4j.Logger;

import com.guillermo.vista.FxmlView;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StageManager {
	// Gestiona la ventana principal (Stage) y cambia la escena (vista) que se muestra en ella
	// No lleva @Component: lo crea AppJavaConfig, cuando ya existe la ventana

	private static final Logger LOG = getLogger(StageManager.class);
	private final Stage primaryStage;
	private final SpringFXMLLoader springFXMLLoader;

	public StageManager(SpringFXMLLoader springFXMLLoader, Stage stage) {
		this.springFXMLLoader = springFXMLLoader;
		this.primaryStage = stage;
	}

	/**
	 * Muestra en la ventana principal la vista indicada
	 */
	public void switchScene(final FxmlView view) {
		Parent viewRootNodeHierarchy = loadViewNodeHierarchy(view.getFxmlFile());
		show(viewRootNodeHierarchy, view.getTitle());
	}

	private void show(final Parent rootnode, String title) {
		Scene scene = prepareScene(rootnode);
		primaryStage.setTitle(title);
		primaryStage.setScene(scene);
		primaryStage.sizeToScene();
		primaryStage.centerOnScreen();

		try {
			primaryStage.show();
		} catch (Exception exception) {
			logAndExit("No se pudo mostrar la vista " + title, exception);
		}
	}

	// Reutiliza la escena si ya existe y solo cambia su contenido (nodo raíz)
	private Scene prepareScene(Parent rootnode) {
		Scene scene = primaryStage.getScene();

		if (scene == null) {
			scene = new Scene(rootnode);
		}
		scene.setRoot(rootnode);
		return scene;
	}

	// Carga el FXML y devuelve su nodo raíz; si falla, cierra la aplicación
	private Parent loadViewNodeHierarchy(String fxmlFilePath) {
		Parent rootNode = null;
		try {
			rootNode = springFXMLLoader.load(fxmlFilePath);
			Objects.requireNonNull(rootNode, "El nodo raíz del FXML no puede ser null");
		} catch (Exception exception) {
			logAndExit("No se pudo cargar la vista " + fxmlFilePath, exception);
		}
		return rootNode;
	}

	private void logAndExit(String errorMsg, Exception exception) {
		LOG.error(errorMsg, exception);
		Platform.exit();
	}
}
