/**
* Clase CirugiaController.java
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
import javafx.scene.control.Label;

@Controller
public class CirugiaController implements Initializable {
	// Controlador de Cirugia.fxml: menú con las acciones del perfil Cirugía

	@FXML
	private Label lblUsuario;

	@Autowired
	private SesionServicio sesionServicio;

	@Lazy
	@Autowired
	private StageManager stageManager;

	// initialize se ejecuta al cargar el FXML, cuando los elementos @FXML ya existen
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		lblUsuario.setText("Sesión iniciada: " + sesionServicio.getSesionActual().getNombre());
	}

	@FXML
	private void cerrarSesion(ActionEvent event) {
		sesionServicio.logout();
		stageManager.switchScene(FxmlView.LOGIN);
	}
}
