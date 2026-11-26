package es.iam.fwtut.rsp.controladores;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import javax.ws.rs.core.MediaType;
import org.reactivestreams.Publisher;
import es.iam.fwiam.lbintegracion.auditoria.interceptors.Auditable;
import org.eclipse.microprofile.reactive.messaging.Channel;

import javax.ws.rs.sse.OutboundSseEvent;
import javax.ws.rs.sse.Sse;
import javax.ws.rs.sse.SseBroadcaster;
import javax.ws.rs.sse.SseEventSink;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import javax.ws.rs.core.Context;
import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Path("saludos")
@Auditable
@OpenAPIDefinition(info = @Info(title = "Tutorial", version = "1.0"), tags = { @Tag(name = "Ejemplos") })
public class SampleController  {

  /*@Inject
  @Channel("frontend") Publisher<String> saludos;

  private static final Logger LOG = LoggerFactory.getLogger(SampleController.class);

  @GET
  @Path("")
  @Produces(MediaType.SERVER_SENT_EVENTS)
  @Operation(summary = "Saludos", operationId = "saludos", description = "Servicio que obtiene los saludos disponibles en un message broker")
  @APIResponses(value = {
      @APIResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(allOf = String.class, implementation = Publisher.class))),
      @APIResponse(responseCode = "404", description = "Not Found"),
  })
  public Publisher<String> getSaludos() {
    LOG.info("Ejecutando el servicio de saludos frontend");
    return saludos;
  }*/
	
  private Sse sse;
  private SseBroadcaster broadcaster;
    
  private static final Logger LOG = LoggerFactory.getLogger(SampleController.class);

  @Incoming("frontend")
  public void recibirSaludo(String saludo) {
	  LOG.info("Mensaje recibido del tópico frontend: " + saludo);
      broadcastData("message", saludo);
  }
  
  @GET
  @Path("")
  @Produces(MediaType.SERVER_SENT_EVENTS)
  @Operation(summary = "Saludos", operationId = "saludos", description = "Servicio que obtiene los saludos disponibles en un message broker")
  @APIResponses(value = {
      @APIResponse(responseCode = "200", description = "OK"),
      @APIResponse(responseCode = "404", description = "Not Found")
  })
  public void getSaludos(@Context SseEventSink sink, @Context Sse sse) {

      if (this.sse == null || this.broadcaster == null) { 
          this.sse = sse;
          this.broadcaster = sse.newBroadcaster();
      }
      
      this.broadcaster.register(sink);
      LOG.info("Nuevo suscriptor SSE registrado");
  }

  private void broadcastData(String name, Object data) {
      if (broadcaster != null) {
          OutboundSseEvent event = sse.newEventBuilder()
                                      .name(name)
                                      .data(data.getClass(), data)
                                      .mediaType(MediaType.APPLICATION_JSON_TYPE)
                                      .build();
          broadcaster.broadcast(event);
      } else {
          LOG.info("No se pudo enviar evento. Broadcaster context no está preparado.");
      }
  }

}
