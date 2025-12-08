package com.fernando.recicla365.recicla365.service;

import com.fernando.recicla365.recicla365.model.Categoria;
import com.fernando.recicla365.recicla365.model.Material;
import com.fernando.recicla365.recicla365.repository.CategoriaRepository;
import com.fernando.recicla365.recicla365.repository.MaterialRepository;
import com.fernando.recicla365.recicla365.dto.MaterialDTO;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;
    private final CategoriaRepository categoriaRepository;

    public MaterialService(MaterialRepository materialRepository, CategoriaRepository categoriaRepository) {
        this.materialRepository = materialRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<MaterialDTO> listarTodos(Long categoriaId) {
        List<Material> lista;

        if (categoriaId != null) {
            lista = materialRepository.findByCategoriaId(categoriaId);
        } else {
            lista = materialRepository.findAll();
        }

        return lista.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public MaterialDTO salvar(MaterialDTO dto) {
        Material material = new Material();

        if (dto.getId() != null) {
            material = materialRepository.findById(dto.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Material não encontrado"));
        }

        material.setNome(dto.getNome());
        material.setUnidadeMedida(dto.getUnidadeMedida());


        material.setPercentualCompensacao(dto.getPercentualCompensacao());

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new EntityNotFoundException("Categoria informada não existe"));

        material.setCategoria(categoria);

        material = materialRepository.save(material);
        return toDTO(material);
    }

    @Transactional
    public void excluir(Long id) {
        if (!materialRepository.existsById(id)) {
            throw new EntityNotFoundException("Material não encontrado");
        }
        materialRepository.deleteById(id);
    }

    private MaterialDTO toDTO(Material entity) {
        MaterialDTO dto = new MaterialDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setUnidadeMedida(entity.getUnidadeMedida());


        dto.setPercentualCompensacao(entity.getPercentualCompensacao());

        dto.setCategoriaId(entity.getCategoria().getId());
        dto.setNomeCategoria(entity.getCategoria().getNome());
        return dto;
    }
}