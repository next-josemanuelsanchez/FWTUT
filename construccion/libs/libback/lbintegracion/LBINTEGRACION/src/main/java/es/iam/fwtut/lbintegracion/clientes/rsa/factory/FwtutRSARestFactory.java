package es.iam.fwtut.lbintegracion.clientes.rsa.factory;

import java.net.URL;

import javax.annotation.Resource;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;

import org.eclipse.microprofile.rest.client.RestClientBuilder;

import es.iam.fwiam.lbintegracion.excepciones.ConfiguracionRuntimeException;
import es.iam.fwtut.lbintegracion.clientes.rsa.FwtutRSARestClient;

@ApplicationScoped
public class FwtutRSARestFactory {
	
 
	/** URL del wsdl del servicio BDC. */
	@Resource(lookup = "java:global/url/ccFWTUT_RSA_ALW")
	private URL wsRSARest;
	

	@Produces
	public FwtutRSARestClient getClienteRest(){
		if (wsRSARest == null) {
			throw new ConfiguracionRuntimeException("E-00001", "No se pudo obtener la URL del servicio REST FWTUT_RSA");
		}
			return RestClientBuilder.newBuilder().baseUrl(wsRSARest)
					.build(FwtutRSARestClient.class);
		
	}
}
