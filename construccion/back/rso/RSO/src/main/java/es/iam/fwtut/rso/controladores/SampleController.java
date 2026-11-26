package es.iam.fwtut.rso.controladores;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.iam.fwiam.lbintegracion.auditoria.interceptors.Auditable;
import es.iam.fwtut.lbcore.dto.Clase;
import es.iam.fwtut.lbcore.neg.Servicio;
import es.iam.fwtut.lbcore.neg.ServicioAsincrono;
import es.iam.fwtut.lbintegracion.clientes.rsa.FwtutRSARestClient;
import es.iam.fwtut.lbintegracion.dominio.ServicioDTO;
import es.iam.fwtut.lbintegracion.dominio.rsa.IdentificacionResponseDTO;

import es.iam.fwtut.rso.util.RsoUtilities;

@Path("saludos")
@Auditable
@OpenAPIDefinition(info = @Info(title = "Tutorial", version = "1.0"), tags = { @Tag(name = "Ejemplos") })
@SecurityRequirement(name = "oauthJwt")
public class SampleController  {
  

  @Inject
  @ConfigProperty(name = "configuracion.proyecto.nombre", defaultValue = "No encontrada")
  private String message;

  @Inject
  private Servicio servicio;
  
  @Inject
  private ServicioAsincrono servicioAsincrono;

  @Inject
  private FwtutRSARestClient fwtutRSARestClient;

  private static final Logger LOG = LoggerFactory.getLogger(SampleController.class);

  @GET
  @Path("")
  @Produces(MediaType.APPLICATION_JSON)
  @Operation(summary = "Saludos", operationId = "saludos", description = "Servicio que obtiene los saludos disponibles")
  @APIResponses(value = {
      @APIResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(allOf = ServicioDTO.class, implementation = List.class))),
      @APIResponse(responseCode = "401", description = "Unauthorized"),
      @APIResponse(responseCode = "403", description = "Forbidden"),
      @APIResponse(responseCode = "404", description = "Not Found"),
  })
  public Response saludos() {
    LOG.info("Ejecutando el servicio de saludos");
    IdentificacionResponseDTO identificacionResponseDTO = fwtutRSARestClient.obtenerAplicacion(message);
    List<ServicioDTO> respuesta = new ArrayList<>();
    List<Clase> listaSalidaNegocio = servicio.saludos();
    for (Clase salidaNegocio : listaSalidaNegocio) {
      ServicioDTO servDTO=RsoUtilities.generarServicioDTO(salidaNegocio);
      servDTO.setSaludo(
        String.format("Aplicacion remota %s_%s con saludo %s", identificacionResponseDTO.getSistemaInformacion(),
            identificacionResponseDTO.getSubsistema(), salidaNegocio.getSaludo()));
      respuesta.add(servDTO);
    }

    return Response.ok(respuesta).build();
  }

  @GET
  @Path("/{idSaludo}")
  @Produces(MediaType.APPLICATION_JSON)
  @Operation(summary = "Saludo", operationId = "getSaludo", description = "Servicio que obtiene el detalle de un saludo")
  @APIResponses(value = {
      @APIResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(allOf = ServicioDTO.class, implementation = List.class))),
      @APIResponse(responseCode = "401", description = "Unauthorized"),
      @APIResponse(responseCode = "403", description = "Forbidden"),
      @APIResponse(responseCode = "404", description = "Not Found"),
  })
  public Response getSaludos(@javax.ws.rs.PathParam("idSaludo") String idSaludo) {
    LOG.info("Ejecutando el servicio de detalle de saludo");
    Clase salidaNegocio = servicio.obtener(Long.valueOf(idSaludo));
      ServicioDTO servDTO = RsoUtilities.generarServicioDTO(salidaNegocio);
      servDTO.setSaludo(salidaNegocio.getSaludo());
    return Response.ok(servDTO).build();
  }


  @POST
  @Path("")
  @Produces(MediaType.APPLICATION_JSON)
  @Operation(summary = "Saludos", operationId = "saludos", description = "Servicio que obtiene los saludos disponibles")
  @APIResponses(value = {
      @APIResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(allOf = ServicioDTO.class, implementation = List.class))),
      @APIResponse(responseCode = "401", description = "Unauthorized"),
      @APIResponse(responseCode = "403", description = "Forbidden"),
      @APIResponse(responseCode = "404", description = "Not Found"),
  })
  public Response create(ServicioDTO alta) {
    LOG.info("Ejecutando el servicio de create saludos");
    Clase entradaNegocio=RsoUtilities.generarClase(alta);
    servicio.crear(entradaNegocio);
    servicioAsincrono.crearAsincrono(entradaNegocio);
    return Response.status(201).build();
  }

}
