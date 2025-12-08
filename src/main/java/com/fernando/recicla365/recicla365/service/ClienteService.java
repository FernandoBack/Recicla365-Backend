package com.fernando.recicla365.recicla365.service;

import com.fernando.recicla365.recicla365.dto.ClienteDTO;
import com.fernando.recicla365.recicla365.model.Cliente;
import com.fernando.recicla365.recicla365.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> listarTodos() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClienteDTO buscarPorId(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
        return toDTO(cliente);
    }

    @Transactional
    public ClienteDTO salvar(ClienteDTO dto) {
        if (dto.getId() == null && repository.existsByCnpj(dto.getCnpj())) {
            throw new IllegalArgumentException("Já existe um cliente com este CNPJ");
        }

        Cliente cliente = new Cliente();
        if (dto.getId() != null) {
            cliente = repository.findById(dto.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
        }

        cliente.setNome(dto.getNome());
        cliente.setCnpj(dto.getCnpj());
        cliente.setAtividadeEconomica(dto.getAtividadeEconomica());
        cliente.setResponsavel(dto.getResponsavel());

        cliente = repository.save(cliente);
        return toDTO(cliente);
    }

    @Transactional
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Cliente não encontrado");
        }
        repository.deleteById(id);
    }

    private ClienteDTO toDTO(Cliente entity) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCnpj(entity.getCnpj());
        dto.setAtividadeEconomica(entity.getAtividadeEconomica());
        dto.setResponsavel(entity.getResponsavel());
        return dto;
    }
}