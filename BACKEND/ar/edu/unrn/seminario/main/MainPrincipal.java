package ar.edu.unrn.seminario.main;

import ar.edu.unrn.seminario.api.IApi;
import ar.edu.unrn.seminario.api.PersistenceApi;

import javax.swing.SwingUtilities;
import ar.edu.unrn.seminario.gui.AVentanaPrincipal;

public class MainPrincipal {

	public static void main(String[] args) {
		 SwingUtilities.invokeLater(() -> {
	            IApi api = new PersistenceApi();
				AVentanaPrincipal ventana = new AVentanaPrincipal();
	             ventana.setVisible(true);
	        });

	}

}
