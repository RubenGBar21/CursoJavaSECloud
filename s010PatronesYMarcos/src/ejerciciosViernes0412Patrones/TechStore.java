package ejerciciosViernes0412Patrones;

import java.util.ArrayList;
import java.util.List;

public class TechStore {

	public static void main(String[] args) {
		
		Tienda t = new Tienda("Supercor");
		Cliente c1 = new Cliente("Pepe");
		Cliente c2 = new Cliente("Paco");
		Cliente c3 = new Cliente("Juan");
		Cliente c4 = new Cliente("Sara");
		
		t.agregarCliente(c1);
		t.agregarCliente(c2);
		t.agregarCliente(c3);
		t.agregarCliente(c4);
		
		System.out.println("================================");
		System.out.println("        TIENDA TECHSTORE        ");
		System.out.println("================================");
		
		t.actualizar("Aceite de Oliva Virgen Extra");
		System.out.println();
		
		t.actualizar("Coca-Cola Zero");
		System.out.println();
		
		t.eliminarCliente(c2);
		System.out.println();
		
		t.actualizar("Fuet");
		
		
	}
	
}

interface Observador {

	public void actualizar(String mensaje);

}

class Tienda {
	
	private String nombre;
	private List<Cliente> clientes;
	
	public Tienda(String nombre) {
		if (nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
		clientes = new ArrayList<>();
	}
	
	public void agregarCliente(Cliente cliente) {
		clientes.add(cliente);
	}
	
	public void eliminarCliente(Cliente cliente) {
		clientes.remove(cliente);
		System.out.println("Pedro se ha dado de baja");
	}
	
	public void notificarClientes(String mensaje) {
		for(Cliente c: clientes) {
			c.actualizar(mensaje);
		}
	}
	
	public void actualizar(String producto) {
		System.out.println("Nuevo producto disponible en" + nombre);
		System.out.println("Notificando a los clientes...");
		notificarClientes("Nuevo producto: " + producto + " en " + nombre);
	}
	
	
}

class Cliente implements Observador {

	private String nombre;

	public Cliente(String nombre) {
		if (nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
	}

	@Override
	public void actualizar(String mensaje) {
		System.out.println("Cliente: " + nombre);
		System.out.println("Notificación: " + mensaje);
	}

}