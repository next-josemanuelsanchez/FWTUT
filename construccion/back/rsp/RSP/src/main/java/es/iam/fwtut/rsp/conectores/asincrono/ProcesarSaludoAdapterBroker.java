package es.iam.fwtut.rsp.conectores.asincrono;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Outgoing;
import javax.enterprise.context.ApplicationScoped;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.eclipse.microprofile.reactive.messaging.Message;
import java.util.concurrent.CompletionStage;
import io.smallrye.reactive.messaging.annotations.Broadcast;
import es.iam.fwtut.lbcore.dto.Saludo;
import es.iam.fwtut.rsp.dominio.SaludoDTO;
import javax.json.bind.Jsonb;
import javax.json.bind.JsonbBuilder;
import javax.json.bind.JsonbException;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.metrics.annotation.Metric;
import org.eclipse.microprofile.metrics.Counter;
import org.eclipse.microprofile.metrics.MetricUnits;
import javax.inject.Inject;
import java.util.Random;
//import javax.ejb.Asynchronous;
import es.iam.arche.wsae.kafka.dto.MensajePeticionMaterializacion;

@ApplicationScoped
public class ProcesarSaludoAdapterBroker {
	
	private static final String MENSAJE_NO_ACK="Mensaje incorrecto";
	private static final String PREFIJO="Saludo recibido: ";
	private static final String MENSAJE_JSONB_ERROR="Error al transformar el mensaje recibido a formato JSON: ";
	private static final Logger LOG = LoggerFactory.getLogger(ProcesarSaludoAdapterBroker.class);
	
	private Random random=new Random();
	
	/*
	 * Métrica para contar los mensajes totales recibidos del tópico "saludos"
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludos","estado=TotalesRecibidos"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludosRecibidosCounter;
	
	/*
	 * Métrica para contar los mensajes recibidos del tópico "saludos" que no se han podido procesar y ha sido necesario procesar de nuevo
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludos","estado=NoProcesados"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludosRecibidosNoProcesadosCounter;
	
	/*
	 * Métrica para contar los mensajes recibidos del tópico "saludos" que se han podido procesar
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludos","estado=Procesados"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludosRecibidosProcesadosCounter;
	
	/*
	 * Métrica para contar los mensajes totales recibidos del tópico "saludas"
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludas","estado=TotalesRecibidos"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludasRecibidosCounter;
	
	/*
	 * Métrica para contar los mensajes no confirmados del tópico "saludas" que se envían a la dead letter queue
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludas","estado=NoConfirmados"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludasNoConfirmadosCounter;
	
	/*
	 * Métrica para contar los mensajes confirmados del tópico "saludas"
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludas","estado=Confirmados"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludasConfirmadosCounter;
	
	
	@Incoming("saludos")                                 
    @Outgoing("frontend")
	@Retry(delay = 2, maxRetries = 5, retryOn = {IllegalArgumentException.class})
	@Broadcast
    public String procesarSaludo(Saludo saludo) {
		saludosRecibidosCounter.inc();
		//Se simula una excepción para demostrar la funcionalidad de reintentos. La primera vez se lanzará una excepción y el
		//mensaje no se procesará ni se confirmará pero se pondrá en juego el mecanismos de reintentos y se podrá terminar de
		//procesar. Si se supera el número máximo de reintentos se confirmará de forma negativa y se aplicará la 
		//estrategia definida para esos casos. Se generan métricas automáticas, aparte de las que la aplicación pueda definir.
		int n = random.nextInt(2);
		if (n < 1) {
			LOG.info("No se puede procesar en estos momentos");
			saludosRecibidosNoProcesadosCounter.inc();
			throw new IllegalArgumentException("No se puede procesar en estos momentos");
		}
		LOG.info("Se puede procesar en estos momentos");
		saludosRecibidosProcesadosCounter.inc();
		return toJSON(transformar(saludo));
	}
	
	private String toJSON(SaludoDTO saludo) {
		String saludoJson=null;
		Jsonb jsonb=null;
		try {
			jsonb = JsonbBuilder.create();
			saludoJson=jsonb.toJson(saludo);
			
		} catch (JsonbException jbe) {
			
			LOG.error(MENSAJE_JSONB_ERROR.concat(jbe.getMessage()));
		} finally {
			try {
				if (jsonb != null) {
					jsonb.close();
				}
			} catch (Exception e) {
				LOG.error(e.getMessage());
			}
		}
		
		return saludoJson;
	}
	
	private SaludoDTO transformar(Saludo value) {
		SaludoDTO saludo=new SaludoDTO();
		saludo.setSaludo(value.getSaludo().toString().toUpperCase());
		String fecha=value.getDia().toString() + "/" + value.getMes().toString() + "/" + value.getAnyo().toString();
		saludo.setFecha(fecha);
		return saludo;
	}
	
	@Incoming("saludas")
	//@Asynchronous                                                  
    public CompletionStage<Void> procesarOtroSaludo(Message<Saludo> saludo) {
		saludasRecibidosCounter.inc();
		String saludoARegistrar=PREFIJO.concat(saludo.getPayload().getSaludo().toString());
		if (! saludo.getPayload().getSaludo().toString().contains("incorrecto")) {
			LOG.info(saludoARegistrar);
			saludasConfirmadosCounter.inc();
			return saludo.ack();
		} else {
			LOG.info(MENSAJE_NO_ACK);
			saludasNoConfirmadosCounter.inc();
			return saludo.nack(new IllegalArgumentException(MENSAJE_NO_ACK));
		}
	}

	@Incoming("arche")                                             
    public CompletionStage<Void> procesarArche(Message<MensajePeticionMaterializacion> saludo) {
		String saludoARegistrar=PREFIJO.concat(saludo.getPayload().getIdPeticion().toString());
		if (! saludo.getPayload().getIdPeticion().toString().contains("incorrecto")) {
			LOG.info(saludoARegistrar);
			return saludo.ack();
		} else {
			LOG.info(MENSAJE_NO_ACK);
			return saludo.nack(new IllegalArgumentException(MENSAJE_NO_ACK));
		}
	}

	
}
