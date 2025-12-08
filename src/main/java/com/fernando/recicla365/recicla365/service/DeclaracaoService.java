package com.fernando.recicla365.recicla365.service;

import com.fernando.recicla365.recicla365.dto.DeclaracaoRequestDTO;
import com.fernando.recicla365.recicla365.dto.DeclaracaoResponseDTO;
import com.fernando.recicla365.recicla365.dto.ItemDeclaracaoRequestDTO;
import com.fernando.recicla365.recicla365.model.*;
import com.fernando.recicla365.recicla365.repository.ClienteRepository;
import com.fernando.recicla365.recicla365.repository.DeclaracaoRepository;
import com.fernando.recicla365.recicla365.repository.MaterialRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeclaracaoService {

    private final DeclaracaoRepository declaracaoRepository;
    private final ClienteRepository clienteRepository;
    private final MaterialRepository materialRepository;

    public DeclaracaoService(DeclaracaoRepository declaracaoRepository, ClienteRepository clienteRepository, MaterialRepository materialRepository) {
        this.declaracaoRepository = declaracaoRepository;
        this.clienteRepository = clienteRepository;
        this.materialRepository = materialRepository;
    }

    private Usuario getUsuarioLogado() {
        return (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @Transactional(readOnly = true)
    public List<DeclaracaoResponseDTO> listarTodas() {
        Usuario usuario = getUsuarioLogado();

        if (Perfil.ADMIN.equals(usuario.getPerfil())) {

            return declaracaoRepository.findAll().stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
        } else {

            if (usuario.getCliente() == null) return List.of();

            return declaracaoRepository.findByClienteId(usuario.getCliente().getId()).stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
        }
    }

    @Transactional(readOnly = true)
    public DeclaracaoResponseDTO buscarPorId(Long id) {
        Declaracao declaracao = declaracaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Declaração não encontrada"));


        Usuario usuario = getUsuarioLogado();
        if (Perfil.USER.equals(usuario.getPerfil())) {
            if (!declaracao.getCliente().getId().equals(usuario.getCliente().getId())) {
                throw new AccessDeniedException("Você não tem permissão para acessar esta declaração.");
            }
        }

        return toDTO(declaracao);
    }

    @Transactional
    public DeclaracaoResponseDTO criar(DeclaracaoRequestDTO request) {
        Usuario usuario = getUsuarioLogado();


        if (Perfil.USER.equals(usuario.getPerfil())) {
            if (!request.getClienteId().equals(usuario.getCliente().getId())) {
                throw new IllegalArgumentException("Você só pode criar declarações para sua empresa vinculada.");
            }
        }

        if (request.getDataFinal().isBefore(request.getDataInicial())) {
            throw new IllegalArgumentException("A data final não pode ser menor que a inicial.");
        }

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado."));

        Declaracao declaracao = new Declaracao();
        declaracao.setCliente(cliente);
        declaracao.setDataDeclaracao(LocalDate.now());
        declaracao.setDataInicialPeriodo(request.getDataInicial());
        declaracao.setDataFinalPeriodo(request.getDataFinal());

        double totalMateriais = 0.0;
        double totalCompensacao = 0.0;

        for (ItemDeclaracaoRequestDTO itemReq : request.getItens()) {
            Material material = materialRepository.findById(itemReq.getMaterialId())
                    .orElseThrow(() -> new EntityNotFoundException("Material ID " + itemReq.getMaterialId() + " não encontrado."));

            ItemDeclaracao item = new ItemDeclaracao();
            item.setMaterial(material);
            item.setPercentualCompensacao(material.getPercentualCompensacao());
            item.setToneladasDeclaradas(itemReq.getToneladasDeclaradas());

            double compensacaoCalculada = itemReq.getToneladasDeclaradas() * (material.getPercentualCompensacao().doubleValue() / 100.0);
            item.setToneladasCompensacao(compensacaoCalculada);

            totalMateriais += item.getToneladasDeclaradas();
            totalCompensacao += item.getToneladasCompensacao();

            declaracao.adicionarItem(item);
        }

        declaracao.setTotalMateriais(totalMateriais);
        declaracao.setTotalCompensacao(totalCompensacao);

        declaracao = declaracaoRepository.save(declaracao);

        return toDTO(declaracao);
    }

    @Transactional
    public void excluir(Long id) {
        Declaracao declaracao = declaracaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Declaração não encontrada"));

        // Validação de segurança para exclusão
        Usuario usuario = getUsuarioLogado();
        if (Perfil.USER.equals(usuario.getPerfil())) {
            if (!declaracao.getCliente().getId().equals(usuario.getCliente().getId())) {
                throw new AccessDeniedException("Você não tem permissão para excluir esta declaração.");
            }
        }

        declaracaoRepository.deleteById(id);
    }

    private DeclaracaoResponseDTO toDTO(Declaracao entity) {
        DeclaracaoResponseDTO dto = new DeclaracaoResponseDTO();
        dto.setId(entity.getId());
        dto.setNomeCliente(entity.getCliente().getNome());
        dto.setDataDeclaracao(entity.getDataDeclaracao());
        dto.setDataInicial(entity.getDataInicialPeriodo());
        dto.setDataFinal(entity.getDataFinalPeriodo());
        dto.setTotalMateriais(entity.getTotalMateriais());
        dto.setTotalCompensacao(entity.getTotalCompensacao());

        List<DeclaracaoResponseDTO.ItemResponseDTO> itensDTO = entity.getItens().stream()
                .map(item -> new DeclaracaoResponseDTO.ItemResponseDTO(
                        item.getMaterial().getNome(),
                        item.getToneladasDeclaradas(),
                        item.getToneladasCompensacao()
                )).collect(Collectors.toList());

        dto.setItens(itensDTO);
        return dto;
    }
}