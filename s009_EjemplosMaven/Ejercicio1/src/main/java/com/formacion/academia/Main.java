package com.formacion.academia;

public class Main {
	
	public static void main(String[] args) {
		
		System.out.println("============================");
		System.out.println("     SISTEMA DE GESTIÓN     ");
		System.out.println("============================");
		
		Academia academiaJava = new Academia("Java Formación");
		Academia academiaWeb = new Academia("Desarrollo Web");
		
		Alumno alumno1 = new Alumno(1, "Ana", 22);
		Alumno alumno2 = new Alumno(2, "Pedro", 25);
		Alumno alumno3 = new Alumno(3, "Laura", 20);
		Alumno alumno4 = new Alumno(4, "Carlos", 28);
		
		academiaJava.matricularAlumno(alumno1);
		academiaJava.matricularAlumno(alumno2);
		academiaWeb.matricularAlumno(alumno3);
		academiaWeb.matricularAlumno(alumno4);
		
		academiaJava.mostrarAlumnos();
		System.out.println("\nTotal alumnos: " + academiaJava.contarAlumnos());
		
		academiaWeb.mostrarAlumnos();
		System.out.println("\nTotal alumnos: " + academiaWeb.contarAlumnos());
		
		System.out.println("============================");
		System.out.println("   Aplicación finalizada    ");
		System.out.println("============================");
		
	}

}
