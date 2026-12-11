package com.CorteIngles.ProyectoConexionBBDD.repository;

import com.CorteIngles.ProyectoConexionBBDD.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer>{
	
	
	
}
