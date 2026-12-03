package ejerciciosJueves0312Patrones;

public class EjerciciosSingleton {

	public static void main(String[] args) {
		
		//ejercicio1();
		//ejercicio2();
		ejecicio3();
		
	}

	public static void ejecicio3() {
		RegistroEventos r1 = RegistroEventos.getInstancia();
		RegistroEventos r2 = RegistroEventos.getInstancia();		
		RegistroEventos r3 = RegistroEventos.getInstancia();
		
		System.out.println(r1.registrarInformacion("Hola buenos dias"));
		System.out.println(r2.registrarAdvertencia("Hola buenas tardes"));
		System.out.println(r3.registrarAdvertencia("Hola buenas noches"));
		
		System.out.println(r1 == r2);
		System.out.println(r2 == r3);
		System.out.println(r1 == r3);
	}

	public static void ejercicio2() {
		GestorBaseDatos g1 = GestorBaseDatos.getInstancia();
		GestorBaseDatos g2 = GestorBaseDatos.getInstancia();
		
		System.out.println(g1.conectar());
		System.out.println(g2.desconectar());
		
		System.out.println(g1 == g2);
	}

	public static void ejercicio1() {
		ConfiguracionApp c1 = ConfiguracionApp.getInstancia();
		ConfiguracionApp c2 = ConfiguracionApp.getInstancia();
		
		System.out.println(c1.toString());
		
		System.out.println(c1 == c2);
	}
	
}

class RegistroEventos {
	
	private static final RegistroEventos instancia = new RegistroEventos();
	
	private RegistroEventos() {
		
	}
	
	public static RegistroEventos getInstancia() {
		return instancia;
	}
	
	public String registrarInformacion(String mensaje) {
		return "INFO: " + mensaje;
	}
	
	public String registrarError(String mensaje) {
		return "ERROR: " + mensaje;
	}
	
	public String registrarAdvertencia(String mensaje) {
		return "WARNING: " + mensaje;
	}
	
}

class GestorBaseDatos {
	
	private static final GestorBaseDatos instancia = new GestorBaseDatos();
	
	private GestorBaseDatos() {
		
	}
	
	public static GestorBaseDatos getInstancia() {
		return instancia;
	}
	
	public String conectar() {
		return "Conexión con la base de datos establecida";
	}
	
	public String desconectar() {
		return "Conexión con la base de datos cerrada";
	}
	
}

class ConfiguracionApp {
	
	private static final ConfiguracionApp instancia = new ConfiguracionApp();
	
	private ConfiguracionApp() {
		
	}
	
	public static ConfiguracionApp getInstancia() {
		return instancia;
	}
	
	@Override
	public String toString() {
		return "Configuración general de la aplicación cargada correctamente";
	}
	
}