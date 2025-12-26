package com.fernando.recicla365.recicla365.controller;

import com.fernando.recicla365.recicla365.dto.PontoColetaDTO;
import com.fernando.recicla365.recicla365.model.PontoColeta;
import com.fernando.recicla365.recicla365.repository.PontoColetaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pontos-coleta")
public class PontoColetaController {

    private final PontoColetaRepository repository;

    public PontoColetaController(PontoColetaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<PontoColeta>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    @Transactional
    public ResponseEntity<PontoColeta> cadastrar(@RequestBody PontoColetaDTO dados) {
        var ponto = new PontoColeta(dados);
        repository.save(ponto);
        return ResponseEntity.ok(ponto);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<PontoColeta> atualizar(@PathVariable Long id, @RequestBody PontoColetaDTO dados) {
        var ponto = repository.getReferenceById(id);
        ponto.atualizarInformacoes(dados);
        return ResponseEntity.ok(ponto);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}