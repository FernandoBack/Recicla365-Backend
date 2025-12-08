package com.fernando.recicla365.recicla365.service;

import com.fernando.recicla365.recicla365.model.Categoria;
import com.fernando.recicla365.recicla365.repository.CategoriaRepository;
import com.fernando.recicla365.recicla365.dto.CategoriaDTO;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;


    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<CategoriaDTO> listarTodas(Long categoriaPaiId) {
        List<Categoria> lista;

        if (categoriaPaiId != null) {
            lista = categoriaRepository.findByCategoriaPaiId(categoriaPaiId);
        } else {
            lista = categoriaRepository.findAll();
        }

        return lista.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CategoriaDTO salvar(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        if (dto.getId() != null) {
            categoria = categoriaRepository.findById(dto.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));
        }

        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());

        if (dto.getCategoriaPaiId() != null) {
            Categoria pai = categoriaRepository.findById(dto.getCategoriaPaiId())
                    .orElseThrow(() -> new EntityNotFoundException("Categoria Pai não encontrada"));
            categoria.setCategoriaPai(pai);
        }

        categoria = categoriaRepository.save(categoria);
        return toDTO(categoria);
    }

    @Transactional
    public void excluir(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new EntityNotFoundException("Categoria não encontrada para exclusão");
        }
        categoriaRepository.deleteById(id);
    }

    private CategoriaDTO toDTO(Categoria entity) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setDescricao(entity.getDescricao());

        if (entity.getCategoriaPai() != null) {
            dto.setCategoriaPaiId(entity.getCategoriaPai().getId());
            dto.setNomeCategoriaPai(entity.getCategoriaPai().getNome());
        }
        return dto;
    }
}