package corenetworks;

public class Pedido {

	private int numeroPedido;
	private double importe;
	private Cliente cliente;
	
	public Pedido() {
		
	}
	
	public Pedido(int numeroPedido, double importe, Cliente cliente) {
		
		if (numeroPedido > 0) {
			this.numeroPedido = numeroPedido;
		}
		
		if (importe > 0) {
			this.importe = importe;
		}
		
		if (cliente != null) {
			this.cliente = cliente;
		}
		
	}

	public int getNumeroPedido() {
		return numeroPedido;
	}

	public void setNumeroPedido(int numeroPedido) {
		if (numeroPedido > 0) {
			this.numeroPedido = numeroPedido;
		}
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		if (importe > 0) {
			this.importe = importe;
		}
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		if (cliente != null) {
			this.cliente = cliente;
		}
	}
	
	@Override
	public String toString() {
		return "===== INFORMACION DEL PEDIDO =====" +
			   "\nNumero de pedido: " + numeroPedido +
			   "\nImporte: " + importe +
			   "\n===== DATOS DEL CLIENTE =====" +
			   cliente.toString();
	}
		
}
