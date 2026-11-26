package es.iam.fwtut.lbcore.dto;

import java.time.ZonedDateTime;

public class Clase {
	private Long id;
	private ZonedDateTime fecha;
	private String saludo;
	private String uuidAleatorio;

	public ZonedDateTime getFecha() {
		return fecha;
	}

	public void setFecha(ZonedDateTime fecha) {
		this.fecha = fecha;
	}

	public String getSaludo() {
		return saludo;
	}

	public void setSaludo(String saludo) {
		this.saludo = saludo;
	}

	public String getUuidAleatorio() {
		return uuidAleatorio;
	}

	public void setUuidAleatorio(String uuidAleatorio) {
		this.uuidAleatorio = uuidAleatorio;
	}
		/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

}
