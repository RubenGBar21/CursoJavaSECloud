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

}