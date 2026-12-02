package miprimerspringboot.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

	@GetMapping("/")
	public String inicio() {
		
		ArrayList<String> nombres = new ArrayList<String>();
		
		nombres.add("Juan");
		nombres.add("Pedro");
		nombres.add("María");
		nombres.add("Ana");
		
		return "Resultado: " + nombres.toString();
	}
	
	@GetMapping("/hola")
	public String saludo() {
		
		return "Hola Buenos Días";
	}

	@GetMapping("/adios")
	public String despedida() {
		
		return "Adiós <br>Buenas <br>Tardes" +
			   "<br><br>" +
			   "<table border=\"1\">" +
			   "<tr>" +
			   "<td>Nombre</td><td>Nota</td>" +
			   "</tr>" +
			   "<tr>" +
			   "<td>Niguel</td><td>10</td>" +
			   "</tr>" +
			   "<tr>" +
			   "<td>Ivan</td><td>3</td>" +
			   "</tr>" +
			   "</table>";
	}
	
}