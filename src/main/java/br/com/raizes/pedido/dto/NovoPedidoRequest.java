package br.com.raizes.pedido.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.util.List;

@Schema(name = "NovoPedidoRequest", description = "DTO de request com dados de novo pedido")
public record NovoPedidoRequest(
        @Schema(description = "ID da unidade do pedido", examples = "1")
        @NotNull(message = "A unidade é obrigatória")
        Long unidadeId,

        @Schema(description = "Canal do pedido", examples = "APP")
        @NotBlank(message = "O canal do pedido é obrigatório")
        String canalPedido,

        @Schema(description = "Id da Promoção (opcional)", examples = "1")
        Long promocaoId,

        @Schema(description = "Forma de pagamento", examples = "MOCK_SUCESSO")
        @NotNull(message = "A forma de pagamento é obrigatória")
        String formaPagamento,

        @NotEmpty(message = "Itens do pedido (obrigatório pelo menos 1)")
        @Valid
        List<ItemPedidoRequest> itens
) {}
