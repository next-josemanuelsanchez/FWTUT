package es.iam.fwtut.lbintegracion.dominio;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwtut.lbintegracion.dominio.rsa.IdentificacionResponseDTO;

@RunWith(MockitoJUnitRunner.class)
public class ServicioDTOTest {

    @Test
	public void getterSetterTest()  {
    	ServicioDTO object = new ServicioDTO();
        object.setSaludo("saludo");
        object.setAnyo(2023);
        object.setMes(10);
        object.setDia(30);
        object.setId(1);
        object.setUuidAleatorio("aleatorio");
        

		assertEquals("saludo", object.getSaludo());
        assertEquals(2023, object.getAnyo());
        assertEquals(10, object.getMes());
        assertEquals(30, object.getDia());
        assertEquals(1, object.getId());
        assertEquals("aleatorio", object.getUuidAleatorio());
	}
    
}
