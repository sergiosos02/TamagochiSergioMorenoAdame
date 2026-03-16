package presentador;

import modelo.mascota;
import vista.EventGUI;
import vista.GUI;

public class app {

	public static void main(String[] args) {

		mascota modelo = new mascota();
		GUI vista = new GUI();
		new EventGUI(modelo, vista);
		
	}

}
