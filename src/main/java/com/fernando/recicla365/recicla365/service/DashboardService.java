package com.fernando.recicla365.recicla365.service;

import com.fernando.recicla365.recicla365.dto.DashboardDTO;
import com.fernando.recicla365.recicla365.model.Perfil;
import com.fernando.recicla365.recicla365.model.Usuario;
import com.fernando.recicla365.recicla365.repository.ItemDeclaracaoRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DashboardService {

    private final ItemDeclaracaoRepository repository;

    public DashboardService(ItemDeclaracaoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<DashboardDTO> buscarDadosDashboard() {
        Usuario usuarioLogado = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (Perfil.ADMIN.equals(usuarioLogado.getPerfil())) {
            return repository.somarPorMaterialGeral();
        } else {

            if (usuarioLogado.getCliente() == null) {
                throw new IllegalStateException("Usuário USER sem cliente vinculado não pode acessar dashboard.");
            }
            return repository.somarPorMaterialDeCliente(usuarioLogado.getCliente().getId());
        }
    }
}