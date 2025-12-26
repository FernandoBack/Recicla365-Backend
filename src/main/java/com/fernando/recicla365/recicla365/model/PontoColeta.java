package com.fernando.recicla365.recicla365.model;

import com.fernando.recicla365.recicla365.dto.PontoColetaDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "pontos_coleta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PontoColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;

    @Embedded
    private Endereco endereco;

    @ElementCollection // Cria uma tabela auxiliar automática para a lista de resíduos
    private List<String> tiposResiduos;

    public PontoColeta(PontoColetaDTO dto) {
        this.nome = dto.nome();
        this.descricao = dto.descricao();
        this.tiposResiduos = dto.tiposResiduos();
        if (dto.endereco() != null) {
            this.endereco = new Endereco(dto.endereco());
        }
    }

    public void atualizarInformacoes(PontoColetaDTO dto) {
        if (dto.nome() != null) this.nome = dto.nome();
        if (dto.descricao() != null) this.descricao = dto.descricao();
        if (dto.tiposResiduos() != null) this.tiposResiduos = dto.tiposResiduos();
        if (dto.endereco() != null) this.endereco.atualizarInformacoes(dto.endereco());
    }
}

