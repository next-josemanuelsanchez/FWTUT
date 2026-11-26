package es.iam.fwtut.wbo.oauth;

import java.io.IOException;
import java.io.PrintWriter;
import java.security.NoSuchAlgorithmException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.iam.fwiam.lbauthcode.dto.UsuarioIdentificado;

@WebServlet(urlPatterns = "/testCache")
public class CacheTestServlet extends HttpServlet {
	private static final long serialVersionUID = -7845864383275457905L;

	@Inject
	TestCacheI testCache;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		UsuarioIdentificado usuario = (UsuarioIdentificado) request.getSession().getAttribute("usuarioIdentificado");
		response.setContentType("text/html");
		try {
			PrintWriter out = response.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("<title>CACHE</title>");
			out.println("</head>");
			out.println("<body bgcolor=\"white\">");
			out.println(usuario.getNombreUsuario());
			out.println(usuario.getAtributo("apellido1"));
			out.println(usuario.getAtributo("apellido2"));
			out.println(usuario.getAtributo("nombre"));
			out.println("</br>");
			try {
				out.println(testCache.testCache(0));
			} catch (NoSuchAlgorithmException e) {
				out.println("Error al obtener el aleatorio");
			}
			out.println("</body>");
			out.println("</html>");
			out.close();
		} catch (IOException e) {
			response.setStatus(503);

		}

	}
}