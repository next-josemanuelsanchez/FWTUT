package es.iam.fwtut.rsc.controladores;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import es.iam.fwiam.lbintegracion.seguridad.perfilusuario.PerfilUsuarioService;

@Path("perfil")
@OpenAPIDefinition(info = @Info(title = "Perfil", version = "1.0"), tags = { @Tag(name = "Perfil") })
@SecurityRequirement(name = "oauthJwt")
public class PerfilController {

    @Inject
    PerfilUsuarioService perfilUsuarioService;

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Saludos", operationId = "saludos", description = "Servicio que obtiene los saludos disponibles")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "OK"),
            @APIResponse(responseCode = "401", description = "Unauthorized"),
            @APIResponse(responseCode = "403", description = "Forbidden"),
            @APIResponse(responseCode = "404", description = "Not Found"),
    })
    public Response getPerfil() {
        return Response.ok(perfilUsuarioService.getUsuario()).build();
    }
}
