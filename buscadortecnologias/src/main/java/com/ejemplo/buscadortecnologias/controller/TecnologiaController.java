package com.ejemplo.buscadortecnologias.controller;

import com.ejemplo.buscadortecnologias.model.Tecnologia;
import com.ejemplo.buscadortecnologias.repository.TecnologiaRepository;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TecnologiaController {

	private final TecnologiaRepository repository;
	
	public TecnologiaController(TecnologiaRepository repository) {
		this.repository = repository;
	}
	
	@GetMapping("/")
	public String inicio(
			@RequestParam(required = false, defaultValue = "") String buscar, Model model
			) {
		List<Tecnologia> resultados;
		
		if (buscar.isEmpty()) {
			
			resultados = repository.findAll();
			
		} else {
			
			resultados = repository.buscarTecnologia(buscar);
			
		}
		
		model.addAttribute("tecnologias", resultados);
		model.addAttribute("buscar", buscar);
		model.addAttribute("total", resultados.size());
		
		return "index";
		
	}
		
	
	
}
