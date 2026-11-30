package com.formacion.academia;

public class Alumno {

	private int id;
	private String nombre;
	private int edad;
	
	public Alumno() {
		
	}
	
	public Alumno(int id, String nombre, int edad) {
		if (id > 0) {
			this.id = id;
		}
		
		if (nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
		
		if (edad > 0) {
			this.edad = edad;
		}
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public int getEdad() {
		return edad;
	}
	
	@Override
	public String toString() {
		return "Nombre: " + nombre +
			   "(Edad: " + edad + ")";
	}
	
}
