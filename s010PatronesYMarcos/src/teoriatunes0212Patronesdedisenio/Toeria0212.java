package teoriatunes0212Patronesdedisenio;

public class Toeria0212 {

	public static void main(String[] args) {
		
		//ejemploSingleton();
		//ejemploSingleton2();
		//factoryMethod();
		
		
	}

	public static void factoryMethod() {
		MaterialBiblioteca material = FabricaMateriales.crear("fisico");
		
		material.mostrarInformacion();
	}

	public static void ejemploSingleton2() {
		Configuracion config = Configuracion.getinstancia();
		config.setIdioma("Inglés");
		
		Configuracion config2 = Configuracion.getinstancia();
		
		System.out.println("Idioma configuracion1: " + config.getIdioma());
		System.out.println("Idioma configuracion2: " + config2.getIdioma());
		System.out.println(config == config2);
	}

	public static void ejemploSingleton() {
		System.out.println(Singleton.getInstancia().toString());
	}
	
}

class FabricaMateriales {
	
	public static MaterialBiblioteca crear(String tipo) {
		MaterialBiblioteca libro = null;
		
		switch (tipo.toLowerCase()) {
		case "fisico":
			libro = new LibroFisico();
			break;
			
		case "digital":
			libro = new LibroDigital();
			break;
		}
		
		return libro;
	}
	
}

class LibroFisico implements MaterialBiblioteca {
	
	@Override
	public void mostrarInformacion() {
		System.out.println("Material: " + LibroFisico.class.getSimpleName());
	}
	
}

class LibroDigital implements MaterialBiblioteca {
	
	@Override
	public void mostrarInformacion() {
		System.out.println("Material: " + LibroDigital.class.getSimpleName());
	}
	
}

interface MaterialBiblioteca {
	
	public void mostrarInformacion();
	
}

class Configuracion {
	
	private static Configuracion instancia;
	
	private String idioma;
	
	public Configuracion() {
		this.idioma = "Español";
	}
	
	public static Configuracion getinstancia() {
		if (instancia == null) {
			instancia = new Configuracion();
		}
		return instancia;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		if (this.idioma != null && !this.idioma.equals("")) {
			this.idioma = idioma;
		};
	}
		
}

class Singleton {
	
	private static final Singleton INSTANCIA = new Singleton();
	
	public Singleton() {
		
	}
	
	public static Singleton getInstancia() {
		return INSTANCIA;
	}
	
	@Override
	public String toString() {
		return "Configuraión de la biblioteca";
	}
	
}
