package es.iam.fwtut.rso.conectores.asincrono;

import es.iam.fwtut.lbcore.neg.EnvioMensajeAdapter;
import es.iam.fwtut.lbcore.dto.Clase;
import javax.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import javax.inject.Inject;
import es.iam.fwtut.lbcore.dto.Saludo;
import javax.annotation.Priority;
import javax.enterprise.inject.Alternative;
import org.eclipse.microprofile.reactive.messaging.OnOverflow;
import org.eclipse.microprofile.metrics.annotation.Metric;
import org.eclipse.microprofile.metrics.Counter;
import org.eclipse.microprofile.metrics.MetricUnits;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
@Alternative
@Priority(javax.interceptor.Interceptor.Priority.APPLICATION + 10)
public class EnvioMensajeAdapterBrokerImpl implements EnvioMensajeAdapter {
	
	private static final Logger LOG = LoggerFactory.getLogger(EnvioMensajeAdapterBrokerImpl.class);
	
	/*
	 * Métrica para contar los mensajes enviados al tópico "saludos"
	 */
	@Inject
	@Metric(name = "MensajesEnviados", tags= {"topico=saludos"}, absolute=true, displayName="Mensajes enviados", unit=MetricUnits.NONE)
	Counter saludosEnviadosCounter;
	
	/*
	 * Métrica para contar los mensajes enviados al tópico "saludas"
	 */
	@Inject
	@Metric(name = "MensajesEnviados", tags= {"topico=saludas"}, absolute=true, displayName="Mensajes enviados", unit=MetricUnits.NONE)
	Counter saludasEnviadosCounter;
	
	
	@Inject
	@Channel("saludos")
	@OnOverflow(value=OnOverflow.Strategy.BUFFER, bufferSize=128) //Se pone a título informativo con los valores por defecto, no es necesario si no se quieren modificar dichos valores.
	Emitter<Saludo> emitterSaludo;
	public void enviarSaludo(Clase clase) {
		LOG.info("Mensaje enviado a fwtut-rso-saludos");
		emitterSaludo.send(crearSaludo(clase));
		saludosEnviadosCounter.inc();
	}
	
	@Inject
	@Channel("saludas")
	Emitter<Saludo> emitterOtroSaludo;
	public void enviarOtroSaludo(Clase clase) {
		//Implementación defensiva para evitar excepciones si no hay suscriptores del canal
		if (emitterOtroSaludo.hasRequests())  {
			LOG.info("Mensaje enviado a fwtut-rso-saludas");
			emitterOtroSaludo.send(crearSaludo(clase));
			saludasEnviadosCounter.inc();
		}
	}
	
	private Saludo crearSaludo(Clase clase) {
		Saludo saludo=new Saludo();
		saludo.setSaludo(clase.getSaludo());
		saludo.setDia(String.valueOf(clase.getFecha().getDayOfMonth()));
		saludo.setMes(String.valueOf(clase.getFecha().getMonth()));
		saludo.setAnyo(String.valueOf(clase.getFecha().getYear()));
		return saludo;
	}
	
}

