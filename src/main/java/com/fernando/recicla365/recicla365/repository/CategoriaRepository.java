package com.fernando.recicla365.recicla365.repository;

import com.fernando.recicla365.recicla365.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByCategoriaPaiId(Long categoriaPaiId);
}