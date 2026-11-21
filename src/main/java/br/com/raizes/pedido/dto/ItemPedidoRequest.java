package br.com.raizes.pedido.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "ItemPedidoRequest", description = "DTO de request com itens de novo pedido")
public record ItemPedidoRequest(
        @Schema(description = "ID do produto do pedido", examples = "1")
        @NotNull(message = "O ID do produto é obrigatório")
        Long produtoId,

        @Schema(description = "Quantidade do produto no pedido", examples = "1")
        @NotNull(message = "A quantidade é obrigatória")
        @Min(value = 1, message = "A quantidade mínima é 1")
        Integer quantidade
) {}
