package br.com.raizes.colaborador.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "CadastroColaboradorRequest", description = "DTO de request com informações para cadastro do colaborador")
public record CadastroColaboradorRequest(
        @Schema(description = "E-mail de login do usuário", examples = "joao@algo.com")
        @NotBlank
        @Email
        String email,

        @Schema(description = "Senha do usuário", examples = "secret")
        @NotBlank
        String senha,

        @Schema(description = "Nome do colaborador", examples = "João")
        @NotBlank
        String nome,

        @Schema(description = "Telefone do colaborador", examples = "99 99999-9999")
        @NotBlank
        String telefone,

        @Schema(description = "Endereço do colaborador", examples = "Rua qualquer, Bairro tal, N- 3, cidade - ST")
        @NotBlank
        String endereco,

        @Schema(description = "Matricula do colaborador", examples = "112456")
        @NotBlank
        String matricula,

        @Schema(description = "Cargo do colaborador", examples = "Cozinheiro")
        @NotBlank
        String cargo,

        @Schema(description = "Perfil/Role do colaborador", examples = "COZINHA")
        @NotBlank
        String perfil,

        @Schema(description = "ID da unidade de lotação do colaborador", examples = "234")
        @NotBlank
        Long unidadeId
) {}
