package vista;

import modelo.mascota;

public class EventGUI {
	
	private mascota modelo;
	private GUI vista;
	
	public EventGUI(mascota modelo, GUI vista) {
		this.modelo = modelo;
		this.vista = vista;

		// Agregar ActionListener a los botones
		vista.getBotonAlimentar().addActionListener(e -> alimentar());
		vista.getBotonJugar().addActionListener(e -> jugar());
		actualizarVista();
	}
	

	//  Método para manejar el evento del botón de alimentar
	private void alimentar() {
		modelo.alimentar();
		actualizarVista();
		
		if(modelo.getEnergia() > 20) {
			vista.setImagen("Mascota feliz");
		}	
		comprobarEstado();
	}
	
	// Método para manejar el evento del botón de jugar
	private void jugar() {
		modelo.jugar();
		actualizarVista();
		
		if(modelo.getFelicidad() > 40) {
			vista.setImagen("Mascota feliz");
		}
		comprobarEstado();
	}
	
	// Método para actualizar la vista con los valores actuales de energía y felicidad de la mascota
	private void actualizarVista() {
		vista.setEnergia(modelo.getEnergia());
		vista.setFelicidad(modelo.getFelicidad());
	}

	// Método para comprobar si la mascota está viva o muerta y actualizar la vista en consecuencia
	private void comprobarEstado() {
		if(!modelo.estaViva()) {
			vista.setImagen("Mascota muerta");
			vista.bloquearBotones();
			vista.mostrarMensaje("Tu mascota ha muerto. Intenta alimentarla o jugar con ella para mantenerla viva.");
		}
	}
	
}
