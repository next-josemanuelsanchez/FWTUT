package es.iam.fwtut.lbcore.adaptadores.asincrono;

import es.iam.fwtut.lbcore.neg.EnvioMensajeAdapter;
import es.iam.fwtut.lbcore.dto.Clase;
import javax.enterprise.context.ApplicationScoped;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class EnvioMensajeAdapterBrokerDefaultImpl implements EnvioMensajeAdapter {
	
	private static final Logger LOG = LoggerFactory.getLogger(EnvioMensajeAdapterBrokerDefaultImpl.class);
	
	public void enviarSaludo(Clase saludo) {
		LOG.info("Implementacion por defecto de envio de mensajes. Mensaje no enviado a fwtut-rso-saludos");
	}
	
	public void enviarOtroSaludo(Clase saludo) {
		LOG.info("Implementacion por defecto de envio de mensajes. Mensaje no enviado a fwtut-rso-saludas");
	}
	
}

