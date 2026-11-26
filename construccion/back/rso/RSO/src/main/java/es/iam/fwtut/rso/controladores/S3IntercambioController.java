package es.iam.fwtut.rso.controladores;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Base64;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;

import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Info;

import es.iam.fwiam.lbintegracion.auditoria.interceptors.Auditable;
import es.iam.fwiam.lbintegracions3.neg.S3IntercambioService;
import es.iam.fwiam.lbintegracions3.neg.exception.RepositorioException;
import es.iam.fwtut.rso.dominio.FicheroVO;

/**
 * Clase que define los servicios REST para monitorizar
 *
 * @author INDRA
 */
@Path("/ficheros")
@OpenAPIDefinition(info = @Info(title = "Monitor", version = "1.0"))
@Auditable
public class S3IntercambioController {


	@Inject
	private S3IntercambioService s3IntercambioService;


	@POST
	@Path("crear")
	@Produces(MediaType.APPLICATION_JSON)
	public Response crear(FicheroVO fichero) throws RepositorioException, IOException {
		java.nio.file.Path temp = Files.createTempFile(fichero.getNombre(), fichero.getExtension());
		byte[] decodedImg = Base64.getDecoder().decode(fichero.getBase64().getBytes(StandardCharsets.UTF_8));
		Files.write(temp, decodedImg);
		String nombre = s3IntercambioService.crear(new File(temp.toUri()));
		return Response.ok(nombre).build();
	}

	@GET
	@Path("borrar/{nombre}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response borrar(@PathParam("nombre") String nombre) throws RepositorioException {
		s3IntercambioService.borrar(nombre);
		return Response.ok().build();
	}

	@GET
	@Path("descargar/{nombre}")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	public Response recuperar(@PathParam("nombre") String nombre) throws RepositorioException {
		InputStream is = s3IntercambioService.descarga(nombre);
		StreamingOutput stream = new StreamingOutput() {
			@Override
			public void write(OutputStream out) throws IOException {
				is.transferTo(out);
				out.flush();
				is.close();
			}
		};
		return Response.ok(stream).build();

	}

}
