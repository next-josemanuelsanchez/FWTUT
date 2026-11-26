package es.iam.fwtut.rsa.controladores.filtros;

import javax.enterprise.context.Dependent;
import javax.enterprise.context.RequestScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Named;

@RequestScoped
public class UserProducer {

	
	private User usuario;
	
	@Produces
	@Dependent
	@Named("audiences")
	public User getUsuario() {
		return this.usuario;
	}

	public void setUsuario(User usuario) {
		this.usuario = usuario;
	}
	
}
