package ejerciciosJueves0312Patrones;

public class EjerciciosFactoryMethod {

	public static void main(String[] args) {
		
		//ejercicio1();
		//ejercicio2();
		//ejericio3();
		
	}

	public static void ejericio3() {
		MetodoPago pago1 = FabricaPagos.crear("tarjeta");
		MetodoPago pago2 = FabricaPagos.crear("paypal");
		MetodoPago pago3 = FabricaPagos.crear("transferencia");
		
		pago1.procesarPago(50);
		pago2.procesarPago(120);
		pago3.procesarPago(250);
	}

	public static void ejercicio2() {
		Notificacion n1 = FabricaNotificaciones.crear("email");
		Notificacion n2 = FabricaNotificaciones.crear("sms");
		Notificacion n3 = FabricaNotificaciones.crear("push");
		
		n1.enviarMensaje();
		n2.enviarMensaje();
		n3.enviarMensaje();
	}

	public static void ejercicio1() {
		Vehiculo v1 = FabricaVehiculos.crear("coche");
		Vehiculo v2 = FabricaVehiculos.crear("moto");
		Vehiculo v3 = FabricaVehiculos.crear("camion");
		
		v1.mostraInformacion();
		v2.mostraInformacion();
		v3.mostraInformacion();
	}
	
}

class FabricaPagos {
	
	public static MetodoPago crear(String tipo) throws IllegalArgumentException {
		
		MetodoPago pago = null;
		
		switch (tipo.toLowerCase()) {
		
			case "tarjeta": {
				pago = new PagoTarjeta();
				break;
			}
			
			case "paypal": {
				pago = new PagoPaypal();
				break;
			}
				
			case "transferencia": {
				pago = new PagoTransferencia();
				break;
			}
			
			default: {
				throw new IllegalArgumentException("Tipo de método de pago no válido: " + tipo);
			}
			
		}
		
		return pago;
	}
	
}

interface MetodoPago {

	public void procesarPago(double cantidad);
	
}

class PagoTransferencia implements MetodoPago {
	
	@Override
	public void procesarPago(double cantidad) {
		System.out.println("Procesando pago de " + cantidad + "€ mediante transferencia bancaria");
	}
}

class PagoPaypal implements MetodoPago {
	
	@Override
	public void procesarPago(double cantidad) {
		System.out.println("Procesando pago de " + cantidad + "€ mediante PayPal");
	}
}

class PagoTarjeta implements MetodoPago {
	
	@Override
	public void procesarPago(double cantidad) {
		System.out.println("Procesando pago de " + cantidad + "€ mediante tarjeta bancaria");
	}
}

class FabricaNotificaciones {
	
	public static Notificacion crear(String tipo) throws IllegalArgumentException {
		
		Notificacion noti = null;
		
		switch (tipo.toLowerCase()) {
		
			case "email": {
				noti = new NotificacionEmail();
				break;
			}
			
			case "sms": {
				noti = new NotificacionSMS();
				break;
			}
				
			case "push": {
				noti = new NotificacionPush();
				break;
			}
			
			default: {
				throw new IllegalArgumentException("Tipo de notificacion no válida: " + tipo);
			}
			
		}
		
		return noti;
	}
	
}

interface Notificacion {
	
	public void enviarMensaje();
	
}

class NotificacionEmail implements Notificacion {

	@Override
	public void enviarMensaje() {
		System.out.println("Enviando notificación por correo electrónico");
	}
	
}

class NotificacionSMS implements Notificacion {

	@Override
	public void enviarMensaje() {
		System.out.println("Enviando notificación por SMS");
	}
	
}

class NotificacionPush implements Notificacion {

	@Override
	public void enviarMensaje() {
		System.out.println("Enviando notificación push");
	}
	
}

class FabricaVehiculos {
	
	public static Vehiculo crear(String tipo) throws IllegalArgumentException {
		
		Vehiculo vehiculo = null;
		
		switch (tipo.toLowerCase()) {
		
			case "coche": {
				vehiculo = new Coche();
				break;
			}
			
			case "moto": {
				vehiculo = new Moto();
				break;
			}
				
			case "camion": {
				vehiculo = new Camion();
				break;
			}
			
			default: {
				throw new IllegalArgumentException("Tipo de vehículo no válido: " + tipo);
			}
			
		}
		
		return vehiculo;
	}
	
}

interface Vehiculo {
	
	public void mostraInformacion();
	
}

class Coche implements Vehiculo {

	@Override
	public void mostraInformacion() {
		
		System.out.println("Vehiculo: " + Coche.class.getSimpleName());
		
	}
	
}

class Moto implements Vehiculo {

	@Override
	public void mostraInformacion() {
		
		System.out.println("Vehiculo: " + Moto.class.getSimpleName());
		
	}
	
}

class Camion implements Vehiculo {

	@Override
	public void mostraInformacion() {
		
		System.out.println("Vehiculo: " + Camion.class.getSimpleName());
		
	}
	
}