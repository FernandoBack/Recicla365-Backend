package com.fernando.recicla365.recicla365.repository;

import com.fernando.recicla365.recicla365.model.Declaracao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeclaracaoRepository extends JpaRepository<Declaracao, Long> {
    List<Declaracao> findByClienteId(Long clienteId);
}