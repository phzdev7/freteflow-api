
package com.freteflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.freteflow.model.Veiculos;
import com.freteflow.repository.FreteRepository;

@Service
public class FreteService {

    private final FreteRepository freteRepository;

    public FreteService(FreteRepository freteRepository) {
        this.freteRepository = freteRepository;
    }

    // LISTAR
    public List<Veiculos> getAll() {
        return freteRepository.findAll();
    }

    // CRIAR
    public Veiculos save(Veiculos veiculos) {
        return freteRepository.save(veiculos);
    }

    // BUSCAR POR ID
    public Veiculos getById(Long id) {
        return freteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    // ATUALIZAR
    public Veiculos update(Long id, Veiculos veiculos) {
        Veiculos veiculoExistente = getById(id);

        return freteRepository.save(veiculoExistente);
    }

    // DELETAR
    public void delete(Long id) {
        freteRepository.deleteById(id);
    }
}
