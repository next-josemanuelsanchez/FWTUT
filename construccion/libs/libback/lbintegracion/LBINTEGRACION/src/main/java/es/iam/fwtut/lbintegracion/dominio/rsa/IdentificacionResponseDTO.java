package es.iam.fwtut.lbintegracion.dominio.rsa;

public class IdentificacionResponseDTO {
	private String sistemaInformacion;
	private String subsistema;

	/**
	 * @return the sistemaInformacion
	 */
	public String getSistemaInformacion() {
		return sistemaInformacion;
	}

	/**
	 * @param sistemaInformacion the sistemaInformacion to set
	 */
	public void setSistemaInformacion(String sistemaInformacion) {
		this.sistemaInformacion = sistemaInformacion;
	}

	/**
	 * @return the subsistema
	 */
	public String getSubsistema() {
		return subsistema;
	}

	/**
	 * @param subsistema the subsistema to set
	 */
	public void setSubsistema(String subsistema) {
		this.subsistema = subsistema;
	}

}
