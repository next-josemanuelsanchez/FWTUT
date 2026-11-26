package es.iam.fwtut.rsa.health;

import java.io.File;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;

@Liveness
@ApplicationScoped
public class DiskSpaceHealthCheck implements HealthCheck {
	
	private static final String DISKSPACE="_DISKSPACE";

	@Inject
	@ConfigProperty(name = "configuracion.proyecto.nombre", defaultValue = "No encontrada")
	private String acronimo;
	
	@Inject
	@ConfigProperty(name = "configuracion.subsistema.nombre", defaultValue = "No encontrada")
	private String subsistema;
    @Override
    public HealthCheckResponse call() {
        File path = new File("/");
        long diskFreeInBytes = 0L;
        try {
            diskFreeInBytes = path.getUsableSpace();
            if (diskFreeInBytes>0) {
            	return HealthCheckResponse.named(acronimo+"_"+subsistema+DISKSPACE).withData(path.getAbsolutePath(), diskFreeInBytes)
                        .up().build();
            	
            }else {
            	return HealthCheckResponse.named(acronimo+"_"+subsistema+DISKSPACE).withData(path.getAbsolutePath(), diskFreeInBytes)
                        .down().build();
            }
        } catch (Exception e) {
        	return HealthCheckResponse.named(acronimo+"_"+subsistema+DISKSPACE).withData("Error", e.getMessage())
                    .down().build();
        }
    }

}