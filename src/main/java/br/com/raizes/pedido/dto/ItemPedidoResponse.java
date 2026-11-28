package br.com.raizes.pedido.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "ItemPedidoResponse", description = "DTO de response com itens do pedido")
public record ItemPedidoResponse(

        @Schema(description = "Nome do produto", examples = "Sanduiche")
        String nomeProduto,

        @Schema(description = "Quantidade do produto no pedido", examples = "1")
        Integer quantidade
) {}