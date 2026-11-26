package es.iam.fwtut.lbcore.dto;

import static org.junit.Assert.assertEquals;

import java.time.ZonedDateTime;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ClaseDTOTest {

    @Test
	public void getterSetterTest()  {
        Clase object = new Clase();
        object.setSaludo("Code");
        ZonedDateTime time = ZonedDateTime.now();
        object.setFecha(time);
        object.setUuidAleatorio("setUuidAleatorio");
		assertEquals("Code", object.getSaludo());
        assertEquals(time, object.getFecha());
        assertEquals("setUuidAleatorio", object.getUuidAleatorio());
	}
}
