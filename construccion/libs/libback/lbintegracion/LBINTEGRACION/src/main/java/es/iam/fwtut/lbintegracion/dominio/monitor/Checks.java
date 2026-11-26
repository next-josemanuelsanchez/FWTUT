package es.iam.fwtut.lbintegracion.dominio.monitor;

import java.util.List;

public class Checks {

	private List<CheckDTO> controles;

	public List<CheckDTO> getChecks() {
		return controles;
	}

	public void setChecks(List<CheckDTO> controles) {
		this.controles = controles;
	}

}
