package es.iam.fwtut.rsp.controladores;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class SampleControllerTest {
	
	SampleController controller=new SampleController();
	
	@Test
	public void sampleControllerTest() {
		controller.recibirSaludo("Saludo");
		
	}
}