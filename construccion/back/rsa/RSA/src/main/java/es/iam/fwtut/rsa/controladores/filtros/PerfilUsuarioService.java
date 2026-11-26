package es.iam.fwtut.rsa.controladores.filtros;

import javax.enterprise.context.Dependent;
import javax.enterprise.inject.spi.CDI;

@Dependent
public class PerfilUsuarioService {

	public User getUsuario() {
		return CDI.current().select(User.class).get();
	}
	
}
