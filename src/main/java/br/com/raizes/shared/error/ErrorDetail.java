package br.com.raizes.shared.error;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "ErrorDetail", description = "Detalhe do erro em um campo específico")
public record ErrorDetail(
        @Schema(description = "Nome do campo inválido", examples = "email")
        String field,

        @Schema(description = "Detalhe do problema no campo", examples = "Não deve estar em branco")
        String issue
) {}
