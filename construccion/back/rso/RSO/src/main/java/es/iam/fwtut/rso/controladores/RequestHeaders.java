package es.iam.fwtut.rso.controladores;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServlet;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.iam.fwtut.rso.dominio.Resultado;

@Path("peticiones")
public class RequestHeaders extends HttpServlet {
	private static final long serialVersionUID = -7845864383275457905L;
	private static final Logger LOG = LoggerFactory.getLogger(RequestHeaders.class);

	@GET
	@Path("")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getHeaders(@Context HttpHeaders headers) {
		LOG.info("Ejecutando el servicio de saludos");
		List<Resultado> respuesta = new ArrayList<>();
		for(String header : headers.getRequestHeaders().keySet()){
			
			respuesta.add( new Resultado(header, headers.getRequestHeader(header) ));
		}

		return Response.ok(respuesta).build();
	}

}