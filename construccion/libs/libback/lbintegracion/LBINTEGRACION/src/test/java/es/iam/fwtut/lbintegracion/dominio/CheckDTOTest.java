package es.iam.fwtut.lbintegracion.dominio;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwtut.lbintegracion.dominio.monitor.CheckDTO;
import es.iam.fwtut.lbintegracion.dominio.monitor.Checks;

@RunWith(MockitoJUnitRunner.class)
public class CheckDTOTest {

    @Test
	public void getterSetterTest()  {
        CheckDTO object = new CheckDTO();
        object.setCode("Code");
        object.setMessage("message");
        object.setResult(1);

		assertEquals("Code", object.getCode());
        assertEquals("message", object.getMessage());
        assertEquals(1, object.getResult());

        Checks checks = new Checks();
        List<CheckDTO> controles = new ArrayList<>();
        controles.add(object);
        checks.setChecks(controles);

        assertEquals(controles, checks.getChecks());
	}
    
}
