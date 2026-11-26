package es.iam.fwtut.rsc.controladores;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet(urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = -7845864383275457405L;

	private static final String F5_COOKIE_NAME = "MRHSession";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {

			String valor = this.getCookieF5(request);

			response.sendRedirect("es.madrid.ampol.mvanddenuncias://login-callback?"+F5_COOKIE_NAME+"="+valor);


		} catch (Exception e) {
			response.setStatus(503);

		}

	}

	private String getCookieF5(HttpServletRequest request) {
		// si no viene la cookie en la request crearla y meterla en la response
		Cookie[] cookies = request.getCookies();
		String valor = "";
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				System.out.println(cookie.getName()+"-"+cookie.getValue());
				if (F5_COOKIE_NAME.equalsIgnoreCase(cookie.getName())) {
					valor = cookie.getValue();
					break;
				}
			}
		}
		return valor;
	}
}