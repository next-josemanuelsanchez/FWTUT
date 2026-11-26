package es.iam.fwtut.rsa.controladores;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracion.excepciones.FwiamException;


@RunWith(MockitoJUnitRunner.class)
public class MonitorControllerTest {

    MonitorController controler = new MonitorController();
    
    @Test
	public void monitorTest() throws FwiamException {
		assertNotNull(controler.monitor());
	}
}
