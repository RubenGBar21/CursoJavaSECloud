package ejerciciosViernes0412Patrones;

public class EjerciciosStrategy {

	public static void main(String[] args) {
		
		//ejercicio1();
		ejercicio2();
		
	}

	public static void ejercicio2() {
		Producto p1 = new Producto("Papas", 20);
		Producto p2 = new Producto("Jamon", 120);
		Producto p3 = new Producto("Lechuga", 30);
		
		p1.establecerDescuento(new Descuento10());
		p2.establecerDescuento(new Descuento20());
		p3.establecerDescuento(new SinDescuento());
		
		p1.mostrarPrecioFinal();
		p2.mostrarPrecioFinal();
		p3.mostrarPrecioFinal();
	}

	public static void ejercicio1() {
		Personaje p1 = new Personaje("Pepe");
		Personaje p2 = new Personaje("Paco");
		Personaje p3 = new Personaje("Maria");
		
		p1.establecerMovimiento(new MovimientoNormal());
		p2.establecerMovimiento(new MovimientoCorrer());
		p3.establecerMovimiento(new MovimientoVolar());
		
		p1.realizarMovimiento();
		p2.realizarMovimiento();
		p3.realizarMovimiento();
	}
	
}

interface EstrategiaDescuento {
	
	double calcularPrecio(double precio);
	
}

class Producto {
	
	private EstrategiaDescuento estrategiaDescuento;
	private String nombre;
	private double precio;
	
	public Producto(String nombre, double precio) {
		if(nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
		if(precio > 0) {
			this.precio = precio;
		}
	}
	
	public void establecerDescuento(EstrategiaDescuento descuento) {
		this.estrategiaDescuento = descuento;
	}
	
	public void mostrarPrecioFinal() {
		
		System.out.println("Precio final de " + nombre + " : " + estrategiaDescuento.calcularPrecio(precio) + "€");
		
	}
	
}

class Descuento10 implements EstrategiaDescuento {

	@Override
	public double calcularPrecio(double precio) {
		return (precio * (100 - 10)/100);
	}
	
}

class Descuento20 implements EstrategiaDescuento {

	@Override
	public double calcularPrecio(double precio) {
		return (precio * (100 - 20)/100);
	}
}

class SinDescuento implements EstrategiaDescuento {

	@Override
	public double calcularPrecio(double precio) {
		return precio;
	}
}

interface EstrategiaMovimiento {
	
	int mover();
	
}

class Personaje {
	
	private String nombre;
	private EstrategiaMovimiento movimiento;
	
	public Personaje(String nombre) {
		if(nombre != null && !nombre.equals("")) {
			this.nombre = nombre;
		}
	}
	
	public void establecerMovimiento(EstrategiaMovimiento movimiento) {
		this.movimiento = movimiento;
	}
	
	public void realizarMovimiento() {
		
		System.out.println(nombre + " se está moviendose a " + movimiento.mover() + "kms\\h");
		
	}
	
}

class MovimientoNormal implements EstrategiaMovimiento {

	@Override
	public int mover() {
		return 10;
	}
	
}

class MovimientoCorrer implements EstrategiaMovimiento {

	@Override
	public int mover() {
		return 20;
	}
}

class MovimientoVolar implements EstrategiaMovimiento {

	@Override
	public int mover() {
		return 60;
	}
}
