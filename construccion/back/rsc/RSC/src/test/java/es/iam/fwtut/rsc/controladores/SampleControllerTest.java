package es.iam.fwtut.rsc.controladores;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import java.time.ZonedDateTime;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracion.excepciones.FwiamException;
import es.iam.fwtut.lbcore.dto.Clase;
import es.iam.fwtut.lbcore.neg.Servicio;
import es.iam.fwtut.lbintegracion.clientes.rsa.FwtutRSARestClient;
import es.iam.fwtut.lbintegracion.dominio.ServicioDTO;

@RunWith(MockitoJUnitRunner.class)
public class SampleControllerTest {

	@InjectMocks
    SampleController controler;

	@Mock
	FwtutRSARestClient fwtutRSARestClient;

	@Mock
	Servicio servicio;
  
	
    
    @Test
	public void saludosTest() throws FwiamException {
		assertNotNull(controler.saludos());
	}

	@Test
	public void saludosAltaTest() throws FwiamException {
		ServicioDTO alta = new ServicioDTO();
		alta.setAnyo(2019);
		alta.setDia(13);
		alta.setMes(8);
		alta.setSaludo("null");
		assertNotNull(controler.create(alta));
	}

	@Test
	public void saludosGetTest() throws FwiamException {
		Clase saludo = new Clase();
		saludo.setId(1l);
		saludo.setSaludo("null");
		saludo.setFecha(ZonedDateTime.now());
		saludo.setUuidAleatorio("null");
		when(servicio.obtener(Mockito.anyLong())).thenReturn(saludo);
		assertNotNull(controler.getSaludos(1));
	}
}
