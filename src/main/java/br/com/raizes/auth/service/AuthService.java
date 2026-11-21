package br.com.raizes.auth.service;

import br.com.raizes.auth.dto.LoginRequest;
import br.com.raizes.auth.dto.LoginResponse;
import br.com.raizes.shared.security.entity.UsuarioEntity;
import br.com.raizes.shared.security.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class AuthService {

    UsuarioRepository repo;
    public AuthService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public LoginResponse login(LoginRequest request) {

        UsuarioEntity usuario = repo.findByEmail(request.email());
        return null;
    }

}
