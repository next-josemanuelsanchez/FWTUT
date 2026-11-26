package es.iam.fwtut.bta.controladores;

import java.io.IOException;
import java.net.URL;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;

import es.iam.fwtut.bta.dominio.monitor.CheckDTO;
import es.iam.fwtut.bta.dominio.monitor.Checks;
import es.iam.fwiam.lbcore.audit.interceptors.Auditable;
/**
 * Clase que define los servicios REST para monitorizar
 *
 * @author INDRA
 */
@Path("/monitor")
@OpenAPIDefinition(info = @Info(title = "Monitor", version = "1.0"))
@Auditable
public class MonitorController  {



	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("")
	@Operation(summary = "Monitor", operationId = "monitor", description = "Monitor de aplicacion")
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = Checks.class))),
			@APIResponse(responseCode = "401", description = "Unauthorized"),
			@APIResponse(responseCode = "403", description = "Forbidden"),
			@APIResponse(responseCode = "404", description = "Not Found"),
//			@APIResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema(implementation = ErrorInfo.class))),
//			@APIResponse(responseCode = "503", description = "Servicio no disponible", content = @Content(schema = @Schema(implementation = ErrorInfo.class))) 
	})
	public Response monitor() {
		Checks check = new Checks();
		List<CheckDTO> resultado = new ArrayList<>();
		CheckDTO monitorDTO = new CheckDTO();
		monitorDTO.setResult(0);
		monitorDTO.setMessage("OK");
		monitorDTO.setCode("JAX-RS");
		resultado.add(monitorDTO);
		check.setChecks(resultado);
		return Response.ok(check).build();
	}


}
