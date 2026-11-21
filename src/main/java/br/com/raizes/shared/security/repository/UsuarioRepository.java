package br.com.raizes.shared.security.repository;

import br.com.raizes.shared.security.entity.UsuarioEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

@ApplicationScoped
public class UsuarioRepository implements PanacheRepositoryBase<UsuarioEntity, UUID> {

    public UsuarioEntity findByEmail(String email) {
        return find("email", email).firstResult();
    }
}
