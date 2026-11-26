package es.iam.fwtut.rsc.controladores;

import static org.junit.Assert.assertNotNull;

import javax.servlet.http.HttpServletRequest;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracion.excepciones.FwiamException;

@RunWith(MockitoJUnitRunner.class)
public class MonitorControllerTest {

    MonitorController controler = new MonitorController();

	@Mock
	HttpServletRequest request;
    
    @Test
	public void monitorTest() throws FwiamException {
		assertNotNull(controler.monitor(request));
	}
}
