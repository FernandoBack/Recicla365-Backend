package com.fernando.recicla365.recicla365.repository;

import com.fernando.recicla365.recicla365.dto.DashboardDTO;
import com.fernando.recicla365.recicla365.model.ItemDeclaracao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemDeclaracaoRepository extends JpaRepository<ItemDeclaracao, Long> {


    @Query("SELECT new com.fernando.recicla365.recicla365.dto.DashboardDTO(i.material.nome, SUM(i.toneladasCompensacao)) " +
            "FROM ItemDeclaracao i " +
            "GROUP BY i.material.nome")
    List<DashboardDTO> somarPorMaterialGeral();


    @Query("SELECT new com.fernando.recicla365.recicla365.dto.DashboardDTO(i.material.nome, SUM(i.toneladasCompensacao)) " +
            "FROM ItemDeclaracao i " +
            "WHERE i.declaracao.cliente.id = :clienteId " +
            "GROUP BY i.material.nome")
    List<DashboardDTO> somarPorMaterialDeCliente(@Param("clienteId") Long clienteId);
}