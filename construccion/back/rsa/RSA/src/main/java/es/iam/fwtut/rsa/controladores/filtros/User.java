package es.iam.fwtut.rsa.controladores.filtros;

import java.security.Principal;
import java.util.Set;

import io.jsonwebtoken.Claims;

public class User implements Principal {

	private static final String CLAIM_NOMBRE = "given_name";
	private static final String CLAIM_APELLIDOS = "family_name";
	private static final String CLAIM_DNI = "dni";
	private static final String CLAIM_EMAIL = "email";
	private static final String CLAIM_TELEFONO = "phone_number";
	private Claims claims;

	public User(Claims claims) {
		super();
		this.claims = claims;
	}
	
	public User() {
		super();
		this.claims = null;
	}

	public String getNombre() {
		String resultado = null;
		if (claims != null) {
			resultado = (String) claims.getOrDefault(CLAIM_NOMBRE, null);
		}
		return resultado;
	}

	public String getApellidos() {
		String resultado = null;
		if (claims != null) {
			resultado = (String) claims.getOrDefault(CLAIM_APELLIDOS, null);
		}
		return resultado;
	}

	public String getDni() {
		String resultado = null;
		if (claims != null) {
			resultado = (String) claims.getOrDefault(CLAIM_DNI, null);
		}
		return resultado;
	}

	public String getEmail() {
		String resultado = null;
		if (claims != null) {
			resultado = (String) claims.getOrDefault(CLAIM_EMAIL, null);
		}
		return resultado;
	}

	public String getNumeroTelefono() {
		String resultado = null;
		if (claims != null) {
			resultado = (String) claims.getOrDefault(CLAIM_TELEFONO, null);
		}
		return resultado;
	}

	public String getNombreUsuario() {
		String resultado = null;
		if (claims != null) {
			resultado = claims.getSubject();
		}
		return resultado;
	}

	public Object getClaim(String nombreClaim, Object valorPorDefecto) {
		Object resultado = null;
		if (claims != null) {
			resultado = claims.getOrDefault(nombreClaim, valorPorDefecto);
		}
		return resultado;
	}

	public Set<String> getNombreClaims() {
		Set<String> claims = null;
		if (this.claims != null) {
			claims = this.claims.keySet();
		}
		return claims;

	}

	public Claims getClaims() {
		return claims;
	}

	public void setClaims(Claims claims) {
		this.claims = claims;
	}

	@Override
	public String getName() {
		return this.getNombreUsuario();
	}

}
