package es.iam.fwtut.lbintegracion.dominio;

public class CrearSaludoDTO {

	private int anyoSaludo;
	private int mesSaludo;
	private int diaSaludo;
	private String saludoSaludo;
	
	
	public int getAnyoSaludo() {
		return anyoSaludo;
	}
	public void setAnyoSaludo(int anyo) {
		this.anyoSaludo = anyo;
	}
	public int getMesSaludo() {
		return mesSaludo;
	}
	public void setMesSaludo(int mes) {
		this.mesSaludo = mes;
	}
	public int getDiaSaludo() {
		return diaSaludo;
	}
	public void setDiaSaludo(int dia) {
		this.diaSaludo = dia;
	}
	public String getSaludoSaludo() {
		return saludoSaludo;
	}
	public void setSaludoSaludo(String saludo) {
		this.saludoSaludo = saludo;
	}

}
