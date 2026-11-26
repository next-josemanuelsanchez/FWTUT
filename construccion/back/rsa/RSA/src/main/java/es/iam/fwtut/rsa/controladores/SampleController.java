package es.iam.fwtut.rsa.controladores;


import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.iam.fwiam.lbintegracion.auditoria.interceptors.Auditable;
import es.iam.fwtut.lbintegracion.dominio.rsa.IdentificacionResponseDTO;

@Path("pruebas")
@Auditable
@OpenAPIDefinition(info = @Info(title = "Tutorial", version = "1.0"), tags = { @Tag(name = "Ejemplos") })
@SecurityRequirement(name = "oauthJwt")
public class SampleController  {
  private static final Logger LOG = LoggerFactory.getLogger(SampleController.class);
  @Inject
  @ConfigProperty(name = "configuracion.proyecto.nombre", defaultValue = "No encontrada")
  private String sistemaInformacion;

  @Inject
  @ConfigProperty(name = "configuracion.subsistema.nombre", defaultValue = "No encontrada")
  private String subsistema;

  @GET
  @Produces(MediaType.APPLICATION_JSON)
	@Path("")
	@Operation(summary = "prueba", operationId = "prueba", description = "prueba")
  public Response message(@QueryParam("aplicacion") String aplicacionLlamante) {
    LOG.info("Llamada desde {}",aplicacionLlamante);
    LOG.debug("Llamada desde {} en debug",aplicacionLlamante);
    IdentificacionResponseDTO identificacionResponseDTO = new IdentificacionResponseDTO();
    identificacionResponseDTO.setSistemaInformacion(sistemaInformacion);
    identificacionResponseDTO.setSubsistema(subsistema);
    return Response.ok(identificacionResponseDTO).build();
  }

}
