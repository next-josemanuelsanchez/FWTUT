package es.iam.fwtut.lbcore.dto;

public class Saludo {
	private String mensaje;
	private String dia;
	private String mes;
	private String anyo;
	
	public void setSaludo(String value) {
		this.mensaje=value;
	}
	
	public void setDia(String value) {
		this.dia=value;
	}
	
	public void setMes(String value) {
		this.mes=value;
	}
	
	public void setAnyo(String value) {
		this.anyo=value;
	}
	
	public String getSaludo() {
		return this.mensaje;
	}
	
	public String getDia() {
		return this.dia;
	}
	
	public String getMes() {
		return this.mes;
	}
	
	public String getAnyo() {
		return this.anyo;
	}
	
}