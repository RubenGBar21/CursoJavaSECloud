package com.renfe.ejercicioLandPage.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.renfe.ejercicioLandPage.model.Trenes;
import com.renfe.ejercicioLandPage.repository.TrenesRepository;

@Controller
public class TrenesController {

	public final TrenesRepository repository;
	
	public TrenesController(TrenesRepository repository) {
		this.repository = repository;
	}
	
	@GetMapping("/")
	public String inicio(Model model) {
		
		List<Trenes> res;
		
		res = repository.findAll();
		model.addAttribute("trenes", res);
		
		return "index";
	}
	
}
