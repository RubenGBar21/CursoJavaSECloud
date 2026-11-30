package corenetworks;

public class Main {

	public static void main(String[] args) {
		
		Cliente c = new Cliente("Ruben", "ruben@email.com");
		Pedido p = new Pedido(1, 10.20, c);
		
		System.out.println(p.toString());
		
	}
	
}
