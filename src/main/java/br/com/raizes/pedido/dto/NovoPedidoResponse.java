package br.com.raizes.pedido.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "NovoPedidoResponse", description = "DTO de response do pedido")
public record NovoPedidoResponse(

        @Schema(description = "Id do pedido", examples = "38")
        Long idPedido,

        @Schema(description = "Forma de pagamento", examples = "MOCK-SUCESSO")
        String formaPagamento,

        @Schema(description = "Total do pedido", examples = "34.50")
        BigDecimal total

) {}
