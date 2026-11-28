package br.com.raizes.cliente.resource;

import br.com.raizes.cliente.dto.CadastrarClienteRequest;
import br.com.raizes.colaborador.dto.CadastroColaboradorRequest;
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

@Path("v1/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Clientes", description = "Endpoint para cadastro de clientes")
public class ClienteResource {

    @Operation(
            summary = "Faz cadastro de novo cliente",
            description = "Cadastra novo cliente (Acesso Publico)."
    )
    @APIResponses({
            @APIResponse(responseCode = "201", description = "Criado com sucesso"),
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
                                            "path": "/v1/clientes",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            )
    })
    @POST
    public Response cadastrar(@Valid CadastrarClienteRequest request) {

        return Response.status(Response.Status.CREATED).build();
    }
}
