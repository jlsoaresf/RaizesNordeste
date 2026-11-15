package br.com.raizes.shared.error;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

@Schema(name = "ErrorResponse", description = "Estrutura padronizada para respostas de erro da API")
public record ErrorResponse(

        @Schema(description = "Código de status HTTP", examples = "400")
        int status,

        @Schema(description = "Nome do erro", examples = "NOME_DO_ERRO")
        String error,

        @Schema(description = "Mensagem explicando o erro", examples = "Dados inválidos na requisição")
        String message,

        @Schema(description = "Lista com detalhes de erro de um campo especifico")
        List<ErrorDetail> details,

        @Schema(description = "Data e hora em que o erro ocorreu", examples = "2026-02-05T12:00:00Z")
        Instant timestamp,

        @Schema(description = "Path da requisição que gerou o erro", examples = "/pedidos")
        String path,

        @Schema(description = "Identificador único do request (não utilizado no momento)", examples = "uuid-opcional")
        String requestId

) {
}
