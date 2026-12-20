/**
* Clase LoginController.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.controlador;

import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.guillermo.config.StageManager;
import com.guillermo.servicio.SesionServicio;
import com.guillermo.vista.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

@Controller
public class LoginController implements Initializable {
	// Controlador de la vista Login.fxml (patrón MVC: la vista es el FXML, y aquí se gestionan sus eventos)
	// @Controller: lo crea Spring, así que puede recibir servicios con @Autowired

	// @FXML enlaza cada atributo con el elemento del FXML que tiene ese mismo fx:id
	@FXML
	private Button btnEntrar;

	@FXML
	private TextField usuario;

	@FXML
	private PasswordField password;

	@FXML
	private Label lblMensaje;

	@Autowired
	private SesionServicio sesionServicio;

	// @Lazy: el StageManager se crea cuando JavaFX ya ha abierto la ventana
	@Lazy
	@Autowired
	private StageManager stageManager;

	/**
	 * Se ejecuta al pulsar "Entrar" (o Intro, porque es el botón por defecto)
	 */
	@FXML
	private void login(ActionEvent event) {
		try {
			if (sesionServicio.login(getUsuario(), getPassword())) {
				abrirVentanaDelRol();
			} else {
				mostrarError("usuario o contraseña incorrectos.");
				password.clear();
			}
		} catch (IllegalArgumentException | IllegalStateException e) {
			// Los servicios lanzan estas excepciones con el motivo ya redactado
			mostrarError(e.getMessage());
		}
	}

	// Cada perfil tiene su propia ventana
	private void abrirVentanaDelRol() {
		switch (sesionServicio.getSesionActual().getPerfil()) {
			case SECRETARIADO -> stageManager.switchScene(FxmlView.SECRETARIADO);
			case ENFERMERIA -> stageManager.switchScene(FxmlView.ENFERMERIA);
			case CIRUGIA -> stageManager.switchScene(FxmlView.CIRUGIA);
			case ADMIN -> stageManager.switchScene(FxmlView.ADMIN);
			case INVITADO -> mostrarError("no se ha podido iniciar la sesión.");
		}
	}

	private void mostrarError(String mensaje) {
		lblMensaje.setText("Error: " + mensaje);
	}

	public String getUsuario() {
		return usuario.getText().trim();
	}

	public String getPassword() {
		return password.getText();
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
	}
}
