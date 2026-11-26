package es.iam.fwtut.lbintegracion.dominio;

public class ServicioDTO {

	private long id;
	private int anyo;
	private int mes;
	private int dia;
	private String saludo;
	private String uuidAleatorio;
	public int getAnyo() {
		return anyo;
	}
	public void setAnyo(int anyo) {
		this.anyo = anyo;
	}
	public int getMes() {
		return mes;
	}
	public void setMes(int mes) {
		this.mes = mes;
	}
	public int getDia() {
		return dia;
	}
	public void setDia(int dia) {
		this.dia = dia;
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
	public long getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}
	

}
