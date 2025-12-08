package com.fernando.recicla365.recicla365.controller;

import com.fernando.recicla365.recicla365.service.MaterialService;
import com.fernando.recicla365.recicla365.dto.MaterialDTO;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materiais")
public class MaterialController {

    private final MaterialService service;


    public MaterialController(MaterialService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MaterialDTO>> listar(@RequestParam(required = false) Long categoriaId) {
        return ResponseEntity.ok(service.listarTodos(categoriaId));
    }

    @PostMapping
    public ResponseEntity<MaterialDTO> criar(@RequestBody @Valid MaterialDTO dto) {
        MaterialDTO novo = service.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaterialDTO> atualizar(@PathVariable Long id, @RequestBody @Valid MaterialDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.salvar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}