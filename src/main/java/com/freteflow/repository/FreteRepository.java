package com.freteflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freteflow.model.Veiculos;

public interface FreteRepository extends JpaRepository <Veiculos, Long>{
	
}
   