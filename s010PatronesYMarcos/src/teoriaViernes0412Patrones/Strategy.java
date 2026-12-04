package teoriaViernes0412Patrones;

public class Strategy {

	public static void main(String[] args) {
		
		GestorPrestamos normal = new GestorPrestamos(new PrestamoNormal());
		GestorPrestamos especial = new GestorPrestamos(new PrestamoEspecial());
		
		normal.mostrarDuracion();
		especial.mostrarDuracion();
		
	}
	
}

interface PoliticaPrestamo {
	
	int calcularDiasPrestamo();
	
}

class GestorPrestamos {
	
	private PoliticaPrestamo politica;
	
	public GestorPrestamos(PoliticaPrestamo politica) {
		this.politica = politica;
	}
	
	public void mostrarDuracion() {
		
		System.out.println("Días de préstamo: " + politica.calcularDiasPrestamo());
		
	}
	
}

class PrestamoNormal implements PoliticaPrestamo {

	@Override
	public int calcularDiasPrestamo() {
		return 15;
	}
	
}

class PrestamoEspecial implements PoliticaPrestamo {

	@Override
	public int calcularDiasPrestamo() {
		return 30;
	}
	
}