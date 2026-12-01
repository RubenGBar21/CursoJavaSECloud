package com.padres.gestionpadres;

public class Main {

	public static void main(String[] args) {
		
		Persona p1 = new Persona("Juan", 40, "12345678A");
		Padre padre = new Padre("Pedro", 45, "87654321B", "Ingeniero");
		Madre madre = new Madre("María", 38, "23456789C", "Doctora");
		Hijo hijo = new Hijo("Luis", 12, "34567890D", "Colegio ABC");
		
		System.out.println("Edad de " + p1.getNombre() + ": " + p1.getEdad());
		p1.saludar();
		p1.cumpliAños();
		System.out.println("Edad de " + p1.getNombre() + ": " + p1.getEdad());
		
		padre.trabajar();
		madre.ejercerProfesion();
		hijo.estudiar();
		
	}
	
}
