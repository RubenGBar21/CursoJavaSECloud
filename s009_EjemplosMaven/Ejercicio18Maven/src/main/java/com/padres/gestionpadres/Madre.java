package com.padres.gestionpadres;

public class Madre extends Persona{
	
private String profesion;
	
	public Madre() {
		super();
	}
	
	public Madre(String nombre, int edad, String dni, String profesion) {
		super(nombre, edad, dni);
		
		if (profesion != null && !profesion.equals("")) {
			this.profesion = profesion;
		}
	}

	public String getProfesion() {
		return profesion;
	}

	public void setProfesion(String profesion) {
		if (profesion != null && !profesion.equals("")) {
			this.profesion = profesion;
		}
	}
	
	public void ejercerProfesion() {
		
		System.out.println("Soy " + this.nombre + " y mi profesión es " + profesion);
		
	}
	
}
