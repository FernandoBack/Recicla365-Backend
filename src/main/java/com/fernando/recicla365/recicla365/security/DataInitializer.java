package com.fernando.recicla365.recicla365.security;

import com.fernando.recicla365.recicla365.model.Perfil;
import com.fernando.recicla365.recicla365.model.Usuario;
import com.fernando.recicla365.recicla365.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!usuarioRepository.existsByNomeUsuario("admin")) {
            Usuario admin = new Usuario();
            admin.setNome("Administrador");
            admin.setNomeUsuario("admin");
            admin.setSenha(passwordEncoder.encode("admin")); // Senha criptografada
            admin.setPerfil(Perfil.ADMIN);

            usuarioRepository.save(admin);
            System.out.println("--- USUÁRIO ADMIN CRIADO COM SUCESSO ---");
        }
    }
}