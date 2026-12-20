/**
* Clase SecretariadoController.java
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
import com.guillermo.enums.Perfil;
import com.guillermo.servicio.SesionServicio;
import com.guillermo.vista.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

@Controller
public class SecretariadoController implements Initializable {
	// Controlador de Secretariado.fxml: menú con las acciones del perfil Secretariado

	@FXML
	private Label lblUsuario;

	@FXML
	private Button btnSalir;

	@Autowired
	private SesionServicio sesionServicio;

	@Lazy
	@Autowired
	private StageManager stageManager;

	// initialize se ejecuta al cargar el FXML, cuando los elementos @FXML ya existen
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		lblUsuario.setText("Sesión iniciada: " + sesionServicio.getSesionActual().getNombre());
		// El Admin también llega aquí desde su menú: para él, el botón vuelve a ese menú
		if (esAdmin()) {
			btnSalir.setText("Volver");
		}
	}

	@FXML
	private void salir(ActionEvent event) {
		if (esAdmin()) {
			stageManager.switchScene(FxmlView.ADMIN);
		} else {
			sesionServicio.logout();
			stageManager.switchScene(FxmlView.LOGIN);
		}
	}

	private boolean esAdmin() {
		return sesionServicio.getSesionActual().getPerfil() == Perfil.ADMIN;
	}
}
