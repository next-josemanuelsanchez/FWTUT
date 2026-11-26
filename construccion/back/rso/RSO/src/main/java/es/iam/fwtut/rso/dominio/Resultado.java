package es.iam.fwtut.rso.dominio;

import java.util.List;

public class Resultado {
	private String nombre;
	private List<String> valor;

	public Resultado(String nombre, List<String> valor) {
		this.nombre = nombre;
		this.valor = valor;
	}

	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the valor
	 */
	public List<String> getValor() {
		return valor;
	}

	/**
	 * @param valor the valor to set
	 */
	public void setValor(List<String> valor) {
		this.valor = valor;
	}
}