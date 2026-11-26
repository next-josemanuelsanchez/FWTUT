package es.iam.fwtut.lbintegracion.clientes.rsa;

import javax.enterprise.context.Dependent;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;

import es.iam.fwiam.lbintegracion.seguridad.clientcredentials.filtros.ClientCredentialsRequestFilter;
import es.iam.fwtut.lbintegracion.dominio.rsa.IdentificacionResponseDTO;

@Path("api/v1/")
@RegisterProvider(ClientCredentialsRequestFilter.class)
@Dependent
public interface FwtutRSARestClient {
   @GET
   @Path("/pruebas")
   @Produces(MediaType.APPLICATION_JSON)
   IdentificacionResponseDTO obtenerAplicacion(@QueryParam("aplicacion") String aplicacion );
}