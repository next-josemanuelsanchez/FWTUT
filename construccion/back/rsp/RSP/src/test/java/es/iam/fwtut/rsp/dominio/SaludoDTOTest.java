package es.iam.fwtut.rsp.dominio;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import es.iam.fwtut.rsp.dominio.monitor.Checks;
import es.iam.fwtut.rsp.dominio.monitor.CheckDTO;
import java.util.List;
import java.util.ArrayList;

public class SaludoDTOTest {
	
	@Test
	public void saludoDTOTest()  {
		SaludoDTO dto=new SaludoDTO();
		dto.setSaludo("Saludo");
		dto.setFecha("01/01/2000");
		assertEquals("Saludo",dto.getSaludo());
		assertEquals("01/01/2000",dto.getFecha());
	}
}