package es.iam.fwtut.lbintegracion.dominio;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwtut.lbintegracion.dominio.rsa.IdentificacionResponseDTO;

@RunWith(MockitoJUnitRunner.class)
public class IdentificacionResponseDTOTest {

    @Test
	public void getterSetterTest()  {
        IdentificacionResponseDTO object = new IdentificacionResponseDTO();
        object.setSistemaInformacion("sistemaInformacion");
        object.setSubsistema("subsistema");

		assertEquals("sistemaInformacion", object.getSistemaInformacion());
        assertEquals("subsistema", object.getSubsistema());
	}
    
}
