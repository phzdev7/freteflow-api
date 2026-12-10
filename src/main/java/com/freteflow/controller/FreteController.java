
package com.freteflow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.freteflow.model.Veiculos;
import com.freteflow.service.FreteService;

@RestController        // ISSO É UMA API REST
@RequestMapping("/api/health")  // MAPEAR AS ROTAS
public class FreteController {

    // INJEÇÃO DE DEPENDÊNCIA

    private final FreteService freteservice;

    public FreteController(FreteService freteService) {
        this.freteservice = freteService;
    }

    // READ - MOSTRAR TODOS OS CARROS CADASTRADOS
    @GetMapping
    public List<Veiculos> gerAll() {
        return freteservice.getAll();
    }

    // CREATE - CADASTRAR VEÍCULO
    @PostMapping
    public Veiculos creat(@RequestBody Veiculos veiculos) {
        return freteservice.save(veiculos);
    }

    // READ - BUSCAR VEÍCULO POR ID
    @GetMapping("/{id}")
    public Veiculos getById(@PathVariable Long id) {
        return freteservice.getById(id);
    }

    // UPDATE - ATUALIZAR VEÍCULO
    @PutMapping("/{id}")
    public Veiculos update(@PathVariable Long id, @RequestBody Veiculos veiculos) {
        return freteservice.update(id, veiculos);
    }

    // DELETE - EXCLUIR VEÍCULO
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        freteservice.delete(id);
    }
}
