package br.com.raizes.pedido.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(name = "PedidoResponse", description = "DTO de response do pedido")
public record PedidoResponse(

        @Schema(description = "Id do pedido", examples = "38")
        Long idPedido,

        @Schema(description = "Status do pedido", examples = "PRONTO")
        String status,

        @Schema(description = "Total do pedido", examples = "34.50")
        BigDecimal total,

        @Schema(description = "Lista dos itens do pedido")
        List<ItemPedidoResponse> itens
) {}