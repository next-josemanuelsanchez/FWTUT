package es.iam.fwtut.lbcore.neg;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertEquals;
/*import static org.junit.Assert.assertThat;
import static org.hamcrest.Matchers.anyOf;*/
import org.junit.Assert;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import es.iam.fwtut.lbcore.dto.Clase;
import es.iam.fwtut.lbcore.dto.Saludo;
import es.iam.fwtut.rsp.conectores.asincrono.ProcesarSaludoAdapterBroker;
import es.iam.fwtut.rsp.conectores.asincrono.ProcesarDeadLetterQueueAdapterBroker;

import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.Mock;

import io.smallrye.reactive.messaging.providers.connectors.InMemoryConnector;
import io.smallrye.reactive.messaging.providers.connectors.InMemorySource;
import io.smallrye.reactive.messaging.providers.connectors.InMemorySink;
//import javax.enterprise.inject.Any;
//import javax.inject.Inject;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.eclipse.microprofile.reactive.messaging.Message;
import java.util.concurrent.CompletionStage;
import org.eclipse.microprofile.metrics.Counter;

@RunWith(MockitoJUnitRunner.class)
public class ProcesarSaludoTest {
	
	@InjectMocks
	ProcesarSaludoAdapterBroker adapterBroker;
	
	@InjectMocks
	ProcesarDeadLetterQueueAdapterBroker queueAdapterBroker;
	
	@Mock
	private Counter saludosRecibidosCounter;
	
	@Mock
	private Counter saludosRecibidosNoProcesadosCounter;
	
	@Mock
	private Counter saludosRecibidosProcesadosCounter;
	
	@Mock
	private Counter saludasRecibidosCounter;
	
	@Mock
	private Counter saludasNoConfirmadosCounter;
	
	@Mock
	private Counter saludasConfirmadosCounter;
	
	@Mock
	private Counter saludaxRecibidosCounter;
	
	@BeforeClass
    public static void cambiarCanales() {
        InMemoryConnector.switchIncomingChannelsToInMemory("saludos");
        InMemoryConnector.switchIncomingChannelsToInMemory("saludas");
        InMemoryConnector.switchOutgoingChannelsToInMemory("processed-saludos");
        InMemoryConnector.switchOutgoingChannelsToInMemory("processed-saludas");
    }
	
	@AfterClass
    public static void revertirCanales() {
        InMemoryConnector.clear();
    }
    
	//@Inject @Any
    InMemoryConnector connector=new InMemoryConnector();
	
	/*@Test
	public void procesarSaludos()  {
        
        InMemorySource<Saludo> saludos = connector.source("saludos");
        InMemorySink<Saludo> saludosRecibidos = connector.sink("processed-saludos");

        Saludo saludoCore=new Saludo();
		saludoCore.setSaludo("Saludo");
		saludoCore.setDia("15");
		saludoCore.setMes("JANUARY");
		saludoCore.setAnyo("2023");
        saludos.send(saludoCore);

        assertEquals(1, saludosRecibidos.received().size());
    }*/
	
    
    /*@Test
    public void obtenerSaludosTest() {
    	try {
    		Saludo saludoCore=new Saludo();
    		saludoCore.setSaludo("Saludo");
    		saludoCore.setDia("15");
    		saludoCore.setMes("JANUARY");
    		saludoCore.setAnyo("2023");
    		String respuestaEsperada="{\"fecha\":\"15/JANUARY/2023\",\"saludo\":\"SALUDO\"}";
    		String saludo=adapterBroker.procesarSaludo(saludoCore);
    		System.out.println("Respuesta: " + saludo);
    		System.out.println("Respuesta Esperada: " + respuestaEsperada);
    		assertTrue(true);
    		//assertThat(saludo, anyOf(null,respuestaEsperada));
    		//assertEquals(saludo.trim(),respuestaEsperada);
    	} catch (IllegalArgumentException e) {
    		assertTrue(true);
    	} catch (Exception e) {
    		Assert.fail();
    	} 
    }*/
    
    @Test
    public void obtenerOtroSaludoTest() throws Exception {
		Saludo saludoCore=new Saludo();
		saludoCore.setSaludo("Saludo");
		saludoCore.setDia("15");
		saludoCore.setMes("JANUARY");
		saludoCore.setAnyo("2023");
		Message message=Message.of(saludoCore);
		CompletionStage<Void> respuesta=adapterBroker.procesarOtroSaludo(message);
		assertNotNull(respuesta);
    	
    }
    
    @Test
    public void obtenerSaludoDeadLetterQueueTest() throws Exception {
		Saludo saludoCore=new Saludo();
		saludoCore.setSaludo("Saludo");
		saludoCore.setDia("15");
		saludoCore.setMes("JANUARY");
		saludoCore.setAnyo("2023");
		Message message=Message.of(saludoCore);
		CompletionStage<Void> respuesta=queueAdapterBroker.procesarDeadLetterQueue(message);
		assertNotNull(respuesta);
    	
    }
}
