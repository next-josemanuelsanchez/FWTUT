package es.iam.fwtut.rsa.controladores.filtros;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.Claims;

import javax.inject.Inject;

import java.io.IOException;

@WebFilter(filterName="/FiltroUsuario",urlPatterns="/*" )
public class UsuarioFilter implements Filter {

	@Inject
	private UserProducer userProducer;

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
 
		 HttpServletRequest peticion= (HttpServletRequest)request;
		 
		 String authHeader=peticion.getHeader("Authorization");
		 processAuthHeader(authHeader);
		 chain.doFilter(request, response);
 	}
 	
 	protected void processAuthHeader(String authorizationHeader) {
		if (authorizationHeader != null && !authorizationHeader.isBlank()) {
			// Extrae el token de la cabecera
			String token = authorizationHeader.substring("Bearer".length()).trim();
			if (token != null && !token.isBlank() && token.lastIndexOf('.') != -1) {
				userProducer.setUsuario(processToken(token));
			}
		}
	}
 
 	protected User processToken(String token) {

		// El token esta validado por wildfly, por lo que no es necesario validarlo
		var tokenOnly = token.substring(0, token.lastIndexOf('.') + 1);
		Claims claims = null;
		try {
			claims = ((Claims) Jwts.parser().parse(tokenOnly).getBody());
		} catch (ExpiredJwtException e) {
			claims = e.getClaims();
		} catch (MalformedJwtException | IllegalArgumentException e) {
			// token incorrecto, lo ignoramos
		}finally{
			if (claims!=null){
				claims.put("token", token);
			}
		}
		return new User(claims);
	}

 	public void init(FilterConfig fConfig) throws ServletException {}
 
}