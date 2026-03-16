package vista;

import javax.swing.*;


public class GUI extends JFrame {

	// Atributos de la GUI
    JButton botonAlimentar = new JButton("Alimentar");
    JButton botonJugar = new JButton("Jugar");

    // Barras de progreso para mostrar la energia y felicidad de la mascota
    JProgressBar barraEnergia = new JProgressBar(0,100);
    JProgressBar barraFelicidad = new JProgressBar(0,100);

    // Etiqueta para mostrar la imagen de la mascota (en este caso solo un texto)
    JLabel imagenMascota = new JLabel("Mascota");

    public GUI() {

    	// Configuración de la ventana
        setTitle("Mascota Virtual");
        setSize(300,300);
        setLayout(new java.awt.FlowLayout());

        add(imagenMascota);

        add(new JLabel("Energia"));
        barraEnergia.setStringPainted(true);
        add(barraEnergia);

        add(new JLabel("Felicidad"));
        barraFelicidad.setStringPainted(true);
        add(barraFelicidad);

        add(botonAlimentar);
        add(botonJugar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        
        
    }
    // Métodos para acceder a los botones y actualizar las barras de progreso e imagen
    public JButton getBotonAlimentar() {
        return botonAlimentar;
    }

    // Método para acceder al botón de jugar
    public JButton getBotonJugar() {
        return botonJugar;
    }

    // Métodos para actualizar las barras de progreso y la imagen de la mascota
    public void setEnergia(int valor) {
        barraEnergia.setValue(valor);
    }

    // Método para actualizar la barra de felicidad
    public void setFelicidad(int valor) {
        barraFelicidad.setValue(valor);
    }

    // Método para actualizar la imagen de la mascota
    public void setImagen(String texto) {
        imagenMascota.setText(texto);
    }

    // Método para bloquear los botones cuando la mascota muere
    public void bloquearBotones() {
        botonAlimentar.setEnabled(false);
        botonJugar.setEnabled(false);
    }

    // Método para mostrar un mensaje de alerta cuando la mascota muere
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(imagenMascota, mensaje);
    }
}

