package com.padres.gestionpadres;

public class Hijo extends Persona{

	private String colegio;
	
	public Hijo() {
		super();
	}
	
	public Hijo(String nombre, int edad, String dni, String colegio) {
		super(nombre, edad, dni);
		
		if (colegio != null && !colegio.equals("")) {
			this.colegio = colegio;
		}
	}

	public String getColegio() {
		return colegio;
	}

	public void setColegio(String colegio) {
		if (colegio != null && !colegio.equals("")) {
			this.colegio = colegio;
		}
	}
	
	public void estudiar() {
		
		System.out.println(this.nombre + " está estudiando en " + colegio);
		
	}
	
}
