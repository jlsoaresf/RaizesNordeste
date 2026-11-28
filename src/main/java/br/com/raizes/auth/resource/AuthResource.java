package br.com.raizes.auth.resource;

import br.com.raizes.auth.dto.LoginRequest;
import br.com.raizes.auth.dto.LoginResponse;
import br.com.raizes.shared.error.ErrorResponse;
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
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("v1/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Auth", description = "Endpoint para login e emissão de tokens")
public class AuthResource {

    @POST
    @Path("/login")
    @Operation(
            summary = "Faz o login do usuário",
            description = "Valida os dados fornecidos e retorna um token JWT para acesso dos endpoints protegidos. (Acesso Publico)"
    )
    @APIResponses({
            @APIResponse(
                    responseCode = "200",
                    description = "Autenticação realizada com sucesso",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON,
                            schema = @Schema(implementation = LoginResponse.class)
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
                                            "path": "/api/auth/login",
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
                                            "path": "/api/auth/login",
                                            "timestamp": "2026-11-14T00:00:00Z",
                                            "requestId": ""
                                        }
                                    """
                            )
                    )
            )
    })
    public Response login(@Valid LoginRequest request) {

        return Response.ok(new LoginResponse("x",1L)).build();
    }
}