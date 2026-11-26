package es.iam.fwtut.rsa.controladores;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracion.excepciones.FwiamException;


@RunWith(MockitoJUnitRunner.class)
public class SampleControllerTest {

	@InjectMocks
    SampleController controler;

  
	
    
    @Test
	public void saludosTest() throws FwiamException {
		assertNotNull(controler.message("TEST"));
	}
}
