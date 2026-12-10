package com.freteflow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.freteflow.model.Veiculos;
import com.freteflow.service.FreteService;

@RestController        //ISSO É UMA API REST
@RequestMapping("/api/health")  //MAPIAR AS ROTAS
public class FreteController {

	//INJEÇÃO DE DEPENDENCIA
	
	private final FreteService freteservice;
	
	public FreteController (FreteService freteService) {
		this.freteservice = freteService;
	}
	
	@GetMapping
	public List<Veiculos> gerAll(){
		return freteservice.getAll();    //MOSTRAR TODOS OS CARROS CADASTRADOS
	}
	
	@PostMapping
	public Veiculos creat(@RequestBody Veiculos veiculos) {
		return freteservice.save(veiculos);
	}
}
