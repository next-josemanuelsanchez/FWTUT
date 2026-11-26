package es.iam.fwtut.rsp.health;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;

@Liveness
@ApplicationScoped
public class ApplicationChecks implements HealthCheck {
	@Inject
	@ConfigProperty(name = "configuracion.proyecto.nombre", defaultValue = "No encontrada")
	private String acronimo;
	
	@Inject
	@ConfigProperty(name = "configuracion.subsistema.nombre", defaultValue = "No encontrada")
	private String subsistema;
	
	
   @Override
   public HealthCheckResponse call() {
      return HealthCheckResponse.up(acronimo+"_"+subsistema);
   }
}