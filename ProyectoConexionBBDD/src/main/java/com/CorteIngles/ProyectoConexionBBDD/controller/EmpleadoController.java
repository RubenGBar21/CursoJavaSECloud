package com.CorteIngles.ProyectoConexionBBDD.controller;

import com.CorteIngles.ProyectoConexionBBDD.model.Empleado;
import com.CorteIngles.ProyectoConexionBBDD.repository.EmpleadoRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmpleadoController {

	private final EmpleadoRepository empleadoRepository;
	
	public EmpleadoController(EmpleadoRepository empleadoRepository) {
		this.empleadoRepository = empleadoRepository;
	}
	
	@GetMapping("/empleados")
	public List<Empleado> listarEmpleados() {
		return empleadoRepository.findAll();
	}
	
}
