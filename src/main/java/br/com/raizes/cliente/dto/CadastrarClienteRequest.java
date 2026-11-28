package br.com.raizes.cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "CadastrarClienteRequest", description = "DTO de request com informações para cadastro do cliente")
public record CadastrarClienteRequest(

    @Schema(description = "E-mail de login do usuário", examples = "joao@algo.com")
    @NotBlank
    @Email
    String email,

    @Schema(description = "Senha do usuário", examples = "secret")
    @NotBlank
    String senha,

    @Schema(description = "Nome do cliente", examples = "João")
    @NotBlank
    String nome,

    @Schema(description = "Telefone do cliente", examples = "99 99999-9999")
    @NotBlank
    String telefone,

    @Schema(description = "Endereço do cliente", examples = "Rua qualquer, Bairro tal, N- 3, cidade - ST")
    @NotBlank
    String endereco
){}
