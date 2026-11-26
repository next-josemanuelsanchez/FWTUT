package es.iam.fwtut.rso.controladores;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertEquals;
import org.mockito.Mock;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbintegracions3.neg.exception.RepositorioException;
import es.iam.fwtut.rso.dominio.FicheroVO;
import es.iam.fwtut.rso.controladores.S3IntercambioController;
import es.iam.fwiam.lbintegracions3.neg.S3IntercambioService;

import java.io.IOException;

@RunWith(MockitoJUnitRunner.class)
public class S3IntercambioControllerTest {

	@InjectMocks
	S3IntercambioController controler;
    
	@Mock
	private S3IntercambioService s3IntercambioService;
	
    @Test
	public void borrarTest() throws RepositorioException {
		assertNotNull(controler.borrar("1"));
	}

	@Test
	public void crearTest() throws RepositorioException, IOException {
		FicheroVO fichero = new FicheroVO();
		fichero.setBase64("base64");
		fichero.setExtension("extension");
		fichero.setNombre("nombre");
		assertEquals("base64",fichero.getBase64());
		assertEquals("extension",fichero.getExtension());
		assertEquals("nombre",fichero.getNombre());
		assertNotNull(controler.crear(fichero));
	}

	@Test
	public void recuperarTest() throws RepositorioException {
		assertNotNull(controler.recuperar("1"));
	}
}

