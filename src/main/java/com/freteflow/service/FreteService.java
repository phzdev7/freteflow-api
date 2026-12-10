package com.freteflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.freteflow.model.Veiculos;
import com.freteflow.repository.FreteRepository;

@Service
public class FreteService {
	

	private final FreteRepository freteRepository;
	
	public FreteService (FreteRepository freteRepository) {
		this.freteRepository = freteRepository;
	}
	
	//LISTAR
	public List<Veiculos> getAll(){
		return freteRepository.findAll();   
	}
	//CRIAR
	public Veiculos save(Veiculos veiculos) {
		return freteRepository.save(veiculos);
	}
	//DELETAR
	public void delete(Long id) {
		freteRepository.deleteById(id);
	}
}
