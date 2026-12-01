package com.padres.gestionpadres;

public class Padre extends Persona{

	private String trabajo;
	
	public Padre() {
		super();
	}
	
	public Padre(String nombre, int edad, String dni, String trabajo) {
		super(nombre, edad, dni);
		
		if (trabajo != null && !trabajo.equals("")) {
			this.trabajo = trabajo;
		}
	}

	public String getTrabajo() {
		return trabajo;
	}

	public void setTrabajo(String trabajo) {
		if (trabajo != null && !trabajo.equals("")) {
			this.trabajo = trabajo;
		}
	}
	
	public void trabajar() {
		
		System.out.println(this.nombre + " está trabajando en/de " + trabajo);
		
	}
	
}
