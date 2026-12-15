package com.renfe.ejercicioLandPage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.renfe.ejercicioLandPage.model.Trenes;

public interface TrenesRepository extends JpaRepository<Trenes, Integer> {

}
