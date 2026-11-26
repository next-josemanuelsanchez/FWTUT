package es.iam.fwtut.rsp.dominio;

import javax.json.bind.annotation.JsonbProperty;
import javax.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({"fecha","saludo"})
public class SaludoDTO {
	
	@JsonbProperty("saludo")
	private String saludo;
	
	@JsonbProperty("fecha")
	private String fecha;
	
	public void setSaludo(String value) {
		this.saludo=value;
	}
	
	public void setFecha(String value) {
		this.fecha=value;
	}
	
	public String getSaludo() {
		return this.saludo;
	}
	
	public String getFecha() {
		return this.fecha;
	}
	
}