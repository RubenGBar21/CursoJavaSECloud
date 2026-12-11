package ejercicioMiercoles0912Singleton;

public class Repaso {

	public static void main(String[] args) {
		
		GestorJuegos g1 = GestorJuegos.getInstancia();
		GestorJuegos g2 = GestorJuegos.getInstancia();
		
		g1.setNombreJugador("Manolito");
		g2.setNivel("2-8");
		
		System.out.println(g2.toString());
		System.out.println("¿Las instancias apuntan a la misma dirección de memoria? " + ((g2 == g1) ? "Sí" : "No"));
		
	}
	
}

class GestorJuegos {
	
	private static GestorJuegos instancia;
	private String nombreJugador;
	private String nivel;
	
	private GestorJuegos() {
		
	}

	public String getNombreJugador() {
		return nombreJugador;
	}

	public void setNombreJugador(String nombreJugador) {
		if(nombreJugador != null && !nombreJugador.equals("")) {
			this.nombreJugador = nombreJugador;
		}
	}

	public String getNivel() {
		return nivel;
	}

	public void setNivel(String nivel) {
		if(nivel != null && !nivel.equals("")) {
			this.nivel = nivel;
		}
	}

	public static GestorJuegos getInstancia() {
		if (instancia == null) {
			instancia = new GestorJuegos();
		}
		
		return instancia;
	}
	
	
	@Override
	public String toString() {
		return "---- PARTIDA ACTUAL ----" +
			   "\nJugador: " + nombreJugador +
			   "\nNivel: " + nivel;
	}
	
}