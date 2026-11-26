package es.iam.fwtut.lbintegracion.dominio;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwtut.lbintegracion.dominio.rsa.IdentificacionResponseDTO;

@RunWith(MockitoJUnitRunner.class)
public class CrearSaludoDTOTest {

    @Test
	public void getterSetterTest()  {
    	CrearSaludoDTO object = new CrearSaludoDTO();
        object.setSaludoSaludo("saludo");
        object.setAnyoSaludo(2023);
        object.setMesSaludo(10);
        object.setDiaSaludo(30);

		assertEquals("saludo", object.getSaludoSaludo());
        assertEquals(2023, object.getAnyoSaludo());
        assertEquals(10, object.getMesSaludo());
        assertEquals(30, object.getDiaSaludo());
	}
    
}
