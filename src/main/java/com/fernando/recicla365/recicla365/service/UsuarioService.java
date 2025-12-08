package com.fernando.recicla365.recicla365.service;

import com.fernando.recicla365.recicla365.dto.UsuarioDTO;
import com.fernando.recicla365.recicla365.model.Cliente;
import com.fernando.recicla365.recicla365.model.Perfil;
import com.fernando.recicla365.recicla365.model.Usuario;
import com.fernando.recicla365.recicla365.repository.ClienteRepository;
import com.fernando.recicla365.recicla365.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, ClienteRepository clienteRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> listarTodos() {
        return usuarioRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UsuarioDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        return toDTO(usuario);
    }

    @Transactional
    public UsuarioDTO salvar(UsuarioDTO dto) {
        Usuario usuario = new Usuario();


        if (dto.getId() == null) {
            if (dto.getSenha() == null || dto.getSenha().isBlank()) {
                throw new IllegalArgumentException("A senha é obrigatória para novos usuários");
            }
            if (usuarioRepository.existsByNomeUsuario(dto.getNomeUsuario())) {
                throw new IllegalArgumentException("Nome de usuário já está em uso");
            }
            usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        } else {

            usuario = usuarioRepository.findById(dto.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));


            if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
                usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
            }
        }

        usuario.setNome(dto.getNome());
        usuario.setNomeUsuario(dto.getNomeUsuario());
        usuario.setPerfil(dto.getPerfil());


        if (Perfil.USER.equals(dto.getPerfil())) {
            if (dto.getClienteId() == null) {
                throw new IllegalArgumentException("Para perfil USER, o Cliente é obrigatório.");
            }
            Cliente cliente = clienteRepository.findById(dto.getClienteId())
                    .orElseThrow(() -> new EntityNotFoundException("Cliente informado não existe"));
            usuario.setCliente(cliente);
        } else {

            if (dto.getClienteId() != null) {
                Cliente cliente = clienteRepository.findById(dto.getClienteId())
                        .orElseThrow(() -> new EntityNotFoundException("Cliente informado não existe"));
                usuario.setCliente(cliente);
            } else {
                usuario.setCliente(null);
            }
        }

        usuario = usuarioRepository.save(usuario);
        return toDTO(usuario);
    }

    @Transactional
    public void excluir(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new EntityNotFoundException("Usuário não encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioDTO toDTO(Usuario entity) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setNomeUsuario(entity.getNomeUsuario());
        dto.setPerfil(entity.getPerfil());


        if (entity.getCliente() != null) {
            dto.setClienteId(entity.getCliente().getId());
            dto.setNomeCliente(entity.getCliente().getNome());
        }
        return dto;
    }
}