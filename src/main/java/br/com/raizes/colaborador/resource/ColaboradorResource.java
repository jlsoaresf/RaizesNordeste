package br.com.raizes.colaborador.resource;


import br.com.raizes.auth.dto.LoginRequest;
import br.com.raizes.auth.dto.LoginResponse;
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

@Path("v1/colaboradores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Colaboradores", description = "Endpoint para cadastro de Colaboradores")
public class ColaboradorResource {

    @Operation(
            summary = "Faz cadastro de novo colaborador",
            description = "Cadastra novo colaborador (Acesso Protegido JWT ROLES {ADMIN})."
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
                                            "path": "/v1/colaboradores",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            ),
            @APIResponse(
                    responseCode = "401",
                    description = "Usuário ou senha incorretos",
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
                                            "path": "v1/colaboradores",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            )
    })
    @POST
    @RolesAllowed("ADMIN")
    @SecurityRequirement(name = "jwt", scopes = {"ADMIN"})
    public Response cadastrar(@Valid CadastroColaboradorRequest request) {

        return Response.status(Response.Status.CREATED).build();
    }
}
