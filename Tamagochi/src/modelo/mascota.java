package modelo;

public class mascota {
	
	private int energia;
	private int felicidad;
	
	//Constructor de la mascota, al crearla esta tiene 50 de energia y 30 de felicidad
	public mascota() {
		this.energia = 50;
		this.felicidad = 30;
	}
	//Si la mascota se alimenta, esta gana energia y felicidad
	public void alimentar() {
		this.energia += 10;
		this.felicidad += 5;
	}
	
	//Si la mascota juega, esta pierda energia pero gana felicidad
	public void jugar() {
		this.energia -= 15;
		this.felicidad += 10;
	}
	
	//Si la energia o la felicidad de la mascota llega a 0, esta muere
	public boolean estaViva() {
		return energia > 0 && felicidad > 0;
	}

	public int getEnergia() {
		return energia;
	}
	
	public int getFelicidad() {
		return felicidad;
	}
}
