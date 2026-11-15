package br.com.raizes.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "LoginRequest", description = "DTO de request com informações para login")
public record LoginRequest(
        @Schema(description = "E-mail de login do usuário", examples = "joao@algo.com")
        @NotBlank
        @Email
        String email,

        @Schema(description = "Senha do usuário", examples = "secret")
        @NotBlank
        String senha
) {
}
