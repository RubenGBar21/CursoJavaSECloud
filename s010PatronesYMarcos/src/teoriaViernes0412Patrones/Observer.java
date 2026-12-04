package teoriaViernes0412Patrones;

import java.util.ArrayList;
import java.util.List;

public class Observer {

	public static void main(String[] args) {
		
		//ejemplo1();
		ejemplo2();
		
	}

	public static void ejemplo2() {
		Canal canal1 = new Canal("Folagor03");
		
		Suscriptor sub1 = new Suscriptor("Ruben");
		Suscriptor sub2 = new Suscriptor("Wolfey");
		Suscriptor sub3 = new Suscriptor("CalvoFurroAlets");
		Suscriptor sub4 = new Suscriptor("Sexkiam");
		Suscriptor sub5 = new Suscriptor("PadresDeFolagor");
		
		canal1.agregarSuscriptor(sub1);
		canal1.agregarSuscriptor(sub2);
		canal1.agregarSuscriptor(sub3);
		canal1.agregarSuscriptor(sub4);
		canal1.agregarSuscriptor(sub5);
		
		canal1.eliminarSuscriptor(sub4);
		
		canal1.publicarVideo("Lo siento otra vez chicos.");
	}

	public static void ejemplo1() {
		LibroObservable libro1 = new LibroObservable("Don Quijote");
		LibroObservable libro2 = new LibroObservable("1984");
		
		Usuario u1 = new Usuario("Ana");
		Usuario u2 = new Usuario("Pedro");
		
		libro1.suscribir(u1);
		libro1.suscribir(u2);
		libro2.suscribir(u2);
		
		libro1.devolver();
		libro2.devolver();
	}
	
}

interface Observador {
	
	public void actualizar(String mensaje);
}

class Canal {
	
	private String titulo;
	private List<Observador> suscriptores;
	
	public Canal(String titulo) {
		if(titulo != null && !titulo.equals("")) {
			this.titulo = titulo;
		}
		suscriptores = new ArrayList<>();
	}
	
	public void agregarSuscriptor(Observador observador) {
		suscriptores.add(observador);
	}
	
	public void eliminarSuscriptor(Observador observador) {
		suscriptores.remove(observador);
	}
	
	public void notificarSuscriptores(String mensaje) {
		for (Observador o: suscriptores) {
			o.actualizar(mensaje);
		}
	}
	
	public void publicarVideo(String video) {
		System.out.println("Nuevo video publicado en el canal " + titulo);
		notificarSuscriptores("Nuevo video publicado: " + video + " | " + titulo);
	}
	
}

class Suscriptor implements Observador {

	private String nombre;
	
	public Suscriptor(String nombre) {
		if(nombre != null && !nombre.equals("")) {
				this.nombre = nombre;
		}
	}
	
	@Override
	public void actualizar(String mensaje) {
		System.out.println(nombre + " has recibido una notificación: " + mensaje);
	}
	
}


class LibroObservable {
	
	private String titulo;
	private boolean disponible;
	
	private List<Observador> observadores = new ArrayList<>();
	
	public LibroObservable(String titulo) {
		if(titulo != null && !titulo.equals("")) {
			this.titulo = titulo;
		}
		this.disponible = false;
	}
	
	public void suscribir(Observador observador) {
		observadores.add(observador);
	}
	
	public void devolver() {
		disponible = true;
		
		for (Observador o: observadores) {
			o.actualizar("El libro " + titulo + " está disponible");
		}
		
	}
	
	public boolean isDisponible() {
		return disponible;
	}
	
}

class Usuario implements Observador {

	private String nombre;
	
	public Usuario(String nombre) {
		if(nombre != null && !nombre.equals("")) {
				this.nombre = nombre;
		}
	}
	
	@Override
	public void actualizar(String mensaje) {
		System.out.println(nombre + " has recibido un mensaje: " + mensaje);
	}
	
}