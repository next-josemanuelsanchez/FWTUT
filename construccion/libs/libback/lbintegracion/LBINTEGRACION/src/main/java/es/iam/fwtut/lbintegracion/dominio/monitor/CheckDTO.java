package es.iam.fwtut.lbintegracion.dominio.monitor;

public class CheckDTO {

	/** El atributo code. */
	private String code;

	/** El atributo result. */
	private int result;

	/** El atributo mensaje. */
	private String message;

	/**
	 * Obtiene code.
	 *
	 * @return code
	 */
	public String getCode() {
		return code;
	}

	/**
	 * Obtiene result.
	 *
	 * @return result
	 */
	public int getResult() {
		return result;
	}

	/**
	 * Establece code.
	 *
	 * @param code nuevo code
	 */
	public void setCode(String code) {
		this.code = code;
	}

	/**
	 * Establece result.
	 *
	 * @param result nuevo result
	 */
	public void setResult(int result) {
		this.result = result;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
