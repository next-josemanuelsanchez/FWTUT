package es.iam.fwtut.rso.controladores;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;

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
import es.iam.fwtut.lbcore.neg.ServicioAsincrono;
import es.iam.fwtut.lbintegracion.clientes.rsa.FwtutRSARestClient;
import es.iam.fwtut.lbintegracion.dominio.ServicioDTO;
import es.iam.fwtut.rso.dominio.FicheroVO;

@RunWith(MockitoJUnitRunner.class)
public class SampleControllerTest {

	@InjectMocks
    SampleController controler;

	@Mock
	private Servicio servicio;
	
	@Mock
	private ServicioAsincrono servicioAsincrono;
  
	@Mock
	private FwtutRSARestClient fwtutRSARestClient;
    
    @Test
	public void monitorTest() throws FwiamException {
		assertNotNull(controler.saludos());
	}

	@Test
	public void createSaludosTest() throws FwiamException {
		FicheroVO fichero = new FicheroVO();
		fichero.setBase64("base64");
		fichero.setExtension("extension");
		fichero.setNombre("nombre");
		assertEquals("base64",fichero.getBase64());
		assertEquals("extension",fichero.getExtension());
		assertEquals("nombre",fichero.getNombre());
		ServicioDTO serv = new ServicioDTO();
		serv.setAnyo(2007);
		serv.setDia(1);
		serv.setMes(1);
		assertNotNull(controler.create(serv));
	}

	@Test
	public void getSaludosTest() throws FwiamException {

		Clase salida = new Clase();
		salida.setFecha(ZonedDateTime.now());
		salida.setId(2L);
		salida.setSaludo("saludo");
		salida.setUuidAleatorio("uuid");
		Mockito.when(servicio.obtener(anyLong())).thenReturn(salida);

		assertNotNull(controler.getSaludos("2"));
	}
}

