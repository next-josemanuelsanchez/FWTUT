package es.iam.fwtut.rsp.conectores.asincrono;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import javax.enterprise.context.ApplicationScoped;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.eclipse.microprofile.reactive.messaging.Message;
import java.util.concurrent.CompletionStage;
import es.iam.fwtut.lbcore.dto.Saludo;
import org.eclipse.microprofile.metrics.annotation.Metric;
import org.eclipse.microprofile.metrics.Counter;
import org.eclipse.microprofile.metrics.MetricUnits;
import javax.inject.Inject;

@ApplicationScoped
public class ProcesarDeadLetterQueueAdapterBroker {
	
	private static final String PREFIJO_DEAD_LETTER_QUEUE="Saludo recibido desde dead letter queue: ";
	private static final Logger LOG = LoggerFactory.getLogger(ProcesarSaludoAdapterBroker.class);
	
	
	/*
	 * Métrica para contar los mensajes totales recibidos del tópico "saludas"
	 */
	@Inject
	@Metric(name = "MensajesRecibidos", tags={"topico=saludax","estado=TotalesRecibidos"}, absolute=true, displayName="Mensajes Recibidos", unit=MetricUnits.NONE)
	Counter saludaxRecibidosCounter;
	
	@Incoming("saludax")
    public CompletionStage<Void> procesarDeadLetterQueue(Message<Saludo> saludo) {
		String saludoARegistrar=PREFIJO_DEAD_LETTER_QUEUE.concat(saludo.getPayload().getSaludo().toString());
		LOG.info(saludoARegistrar);
		saludaxRecibidosCounter.inc();
		return saludo.ack();
	}
	
}
