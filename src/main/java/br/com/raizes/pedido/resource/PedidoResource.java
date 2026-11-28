package br.com.raizes.pedido.resource;

import br.com.raizes.auth.dto.LoginRequest;
import br.com.raizes.auth.dto.LoginResponse;
import br.com.raizes.colaborador.dto.CadastroColaboradorRequest;
import br.com.raizes.pedido.dto.NovoPedidoRequest;
import br.com.raizes.pedido.dto.NovoPedidoResponse;
import br.com.raizes.shared.error.ErrorResponse;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("v1/pedidos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Pedidos", description = "Endpoint para fazer e visualizar pedidos")
public class PedidoResource {

    @POST
    @Operation(
            summary = "Realiza novo pedido",
            description = "Realiza novo pedido (Acesso Protegido JWT ROLES {CLIENTE, ATENDENTE})."
    )
    @APIResponses({
            @APIResponse(
                    responseCode = "201",
                    description = "Pedido criado com sucesso.",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = NovoPedidoResponse.class)
                    )
            ),
            @APIResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou ausentes",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Bad Request",
                                    value = """
                                        {
                                            "status": 400,
                                            "error": "Bad Request",
                                            "message": "Mensagem erro",
                                            "details": [],
                                            "path": "v1/pedidos",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            ),
            @APIResponse(
                    responseCode = "401",
                    description = "Não autorizado",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Unauthorized",
                                    value = """
                                        {
                                            "status": 401,
                                            "error": "Unauthorized",
                                            "message": "Mensagem erro",
                                            "details": [],
                                            "path": "v1/pedidosn",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            ),
            @APIResponse(
                    responseCode = "404",
                    description = "Produto Inexistente",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Unauthorized",
                                    value = """
                                        {
                                            "status": 404,
                                            "error": "Not Found",
                                            "message": "Mensagem erro",
                                            "details": [],
                                            "path": "v1/pedidosn",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            )
    })
    @RolesAllowed({"CLIENTE", "ATENDENTE"})
    @SecurityRequirement(name = "jwt", scopes = {"CLIENTE", "ATENDENTE"})
    public Response cadastrar(@Valid NovoPedidoRequest request) {

        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    @Operation(
            summary = "Realiza novo pedido",
            description = "Realiza novo pedido (Acesso Protegido JWT ROLES {CLIENTE, ATENDENTE})."
    )
    @APIResponses({
            @APIResponse(
                    responseCode = "201",
                    description = "Pedido criado com sucesso.",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = NovoPedidoResponse.class)
                    )
            ),
            @APIResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou ausentes",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Bad Request",
                                    value = """
                                        {
                                            "status": 400,
                                            "error": "Bad Request",
                                            "message": "Mensagem erro",
                                            "details": [],
                                            "path": "v1/pedidos",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            ),
            @APIResponse(
                    responseCode = "401",
                    description = "Não autorizado",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Unauthorized",
                                    value = """
                                        {
                                            "status": 401,
                                            "error": "Unauthorized",
                                            "message": "Mensagem erro",
                                            "details": [],
                                            "path": "v1/pedidosn",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            ),
            @APIResponse(
                    responseCode = "404",
                    description = "Produto Inexistente",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Unauthorized",
                                    value = """
                                        {
                                            "status": 404,
                                            "error": "Not Found",
                                            "message": "Mensagem erro",
                                            "details": [],
                                            "path": "v1/pedidosn",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            )
    })
    @RolesAllowed({"CLIENTE", "ATENDENTE"})
    @SecurityRequirement(name = "jwt", scopes = {"CLIENTE", "ATENDENTE"})
    public Response cadastrar(@Valid NovoPedidoRequest request) {

        return Response.status(Response.Status.CREATED).build();
    }
}
