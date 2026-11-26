package es.iam.fwtut.lbintegracion.clientes;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracion.excepciones.ConfiguracionRuntimeException;
import es.iam.fwtut.lbintegracion.clientes.rsa.factory.FwtutRSARestFactory;

@RunWith(MockitoJUnitRunner.class)
public class FwtutRSARestClientTest {
    @Test (expected = ConfiguracionRuntimeException.class)
	public void createErrorTest()  {
        FwtutRSARestFactory factory = new FwtutRSARestFactory();
        factory.getClienteRest();
    }
}
