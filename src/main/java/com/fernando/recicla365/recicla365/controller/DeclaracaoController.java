package com.fernando.recicla365.recicla365.controller;

import com.fernando.recicla365.recicla365.dto.DeclaracaoRequestDTO;
import com.fernando.recicla365.recicla365.dto.DeclaracaoResponseDTO;
import com.fernando.recicla365.recicla365.service.DeclaracaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/declaracoes")
public class DeclaracaoController {

    private final DeclaracaoService service;

    public DeclaracaoController(DeclaracaoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DeclaracaoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeclaracaoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<DeclaracaoResponseDTO> criar(@RequestBody @Valid DeclaracaoRequestDTO dto) {
        DeclaracaoResponseDTO nova = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nova);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}