package com.fernando.recicla365.recicla365.repository;

import com.fernando.recicla365.recicla365.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByCategoriaId(Long categoriaId);
}