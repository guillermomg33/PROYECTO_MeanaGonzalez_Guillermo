/**
* Enum FxmlView.java
*
* @author GUILLERMO MEANA GONZÁLEZ
* @version 2.0
*/

package com.guillermo.vista;

import java.util.ResourceBundle;

public enum FxmlView {
	// Cada vista de la aplicación: su fichero FXML (en resources/fxml)
	// y el título de la ventana, que se lee de Bundle.properties
	LOGIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("login.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Login.fxml";
		}
	},
	SECRETARIADO {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("secretariado.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Secretariado.fxml";
		}
	},
	ENFERMERIA {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("enfermeria.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Enfermeria.fxml";
		}
	},
	CIRUGIA {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("cirugia.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Cirugia.fxml";
		}
	},
	ADMIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("admin.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Admin.fxml";
		}
	};

	public abstract String getTitle();

	public abstract String getFxmlFile();

	String getStringFromResourceBundle(String key) {
		return ResourceBundle.getBundle("Bundle").getString(key);
	}
}
