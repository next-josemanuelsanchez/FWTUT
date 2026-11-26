package es.iam.fwtut.rsp.health;


import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

@Readiness
@ApplicationScoped
public class MemoryHealthCheck implements HealthCheck {

	@Inject
	@ConfigProperty(name = "configuracion.proyecto.nombre", defaultValue = "No encontrada")
	private String acronimo;

	@Inject
	@ConfigProperty(name = "configuracion.subsistema.nombre", defaultValue = "No encontrada")
	private String subsistema;

	@Override
	public HealthCheckResponse call() {

		int mb = 1024 * 1024;

		Runtime instance = Runtime.getRuntime();

		return HealthCheckResponse.named(acronimo + "_" + subsistema + "_MEMORIA")
				.withData("MEMORIA_TOTAL", instance.totalMemory() / mb)
				.withData("MEMORIA_LIBRE", instance.freeMemory() / mb)
				.withData("MEMORIA_USADA", (instance.totalMemory() - instance.freeMemory()) / mb)
				.withData("MEMORIA_MAXIMA", instance.maxMemory() / mb).up().build();

	}

}