package com.padres.gestionpadres;

public class Persona {

	protected String nombre;
	protected int edad;
	protected String dni;
	
	public Persona() {
		
	}
	
	public Persona(String nombre, int edad, String dni) {
		if (nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
		
		if (edad > 0) {
			this.edad = edad;
		}
		
		if (dni != null && !dni.equals("")) {
			this.dni = dni;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if (nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		if (edad > 0) {
			this.edad = edad;
		}
	}

	public String getDni() {
		return dni;
	}
	
	public void saludar() {
		
		System.out.println("Hola me llamo " + nombre + " y tengo " + edad + " años");
		
	}
	
	
	public void cumpliAños() {
		
		this.edad++;
		
	}
}
