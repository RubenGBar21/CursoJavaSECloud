package corenetworks;

public class Cliente {

	private String nombre;
	private String email;
	
	public Cliente() {
		
	}
	
	public Cliente(String nombre, String email) {
		
		if(nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
		
		if(email != null && !email.equals("")) {
			this.email = email;
		}
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if(nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if(email != null && !email.equals("")) {
			this.email = email;
		}
	}
	
	@Override
	public String toString() {
		return "\nNombre: " + nombre + 
			   "\nEmail: " + email;
	}
	
}
