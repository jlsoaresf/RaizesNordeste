package br.com.raizes.auth.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "LoginResponse", description = "DTO de response com o token JWT")
public record LoginResponse(
        @Schema(description = "Token JWT gerado", examples = "sdfwefrw989werw9...")
        String token,

        @Schema(description = "Tempo de expiração em segundos", examples = "3800")
        long expiresIn
) {}
