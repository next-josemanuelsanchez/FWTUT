package es.iam.fwtut.rso.controladores;

import static org.junit.Assert.assertNotNull;

import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MultivaluedHashMap;
import javax.ws.rs.core.MultivaluedMap;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracion.excepciones.FwiamException;

@RunWith(MockitoJUnitRunner.class)
public class MonitorControllerTest {

    MonitorController controler = new MonitorController();
	/*@Mock
	HttpHeaders headers;
	RequestHeaders contr = new RequestHeaders();*/
    
    @Test
	public void monitorTest() throws FwiamException {
		assertNotNull(controler.monitor());
	}

	/*@Test
	public void RequestHeadersTest() throws FwiamException {
		MultivaluedMap<String, String> header = new MultivaluedHashMap<>();
		header.putSingle("dff", "dfdf");
		Mockito.when(headers.getRequestHeaders()).thenReturn(header);
		assertNotNull(contr.getHeaders(headers));
	}*/
}
