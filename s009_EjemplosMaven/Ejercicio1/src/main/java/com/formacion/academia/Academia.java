package com.formacion.academia;

import java.util.ArrayList;

public class Academia {

	private String nombre;
	private ArrayList<Alumno> alumnos;
	
	public Academia() {
		
	}
	
	public Academia(String nombre) {
		if (nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
		
		this.alumnos = new ArrayList<Alumno>();
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public void matricularAlumno(Alumno alumno) {
		
		if (alumno != null) {
			alumnos.add(alumno);
		}
		
		System.out.println("Alumno matriculado: " + alumno.getNombre());
		
	}
	
	public void mostrarAlumnos() {
		
		System.out.println("\nACADEMIA: " + nombre);
		System.out.println("\nAlumnos matriculados: ");
		
		for (Alumno alumno: alumnos) {
			
			System.out.println(" - " + alumno);
			
		}
		
	}
	
	public int contarAlumnos() {
		return alumnos.size();
	}
	
}
