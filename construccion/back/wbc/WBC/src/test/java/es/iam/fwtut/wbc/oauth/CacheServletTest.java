package es.iam.fwtut.wbc.oauth;

import static org.junit.Assert.fail;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwiam.lbauthcode.dto.UsuarioIdentificado;

@RunWith(MockitoJUnitRunner.class)
public class CacheServletTest {
	@InjectMocks
	CacheTestServlet cacheTestServlet;

    @Mock
	TestCacheI testCache;

	@Mock
	HttpServletRequest request;
	@Mock
	HttpServletResponse response;
	@Mock
	HttpSession httpSession;

	@Mock
	UsuarioIdentificado usuarioIdentificado;
	@Mock
	PrintWriter out;

    @Test
	public void saludosTest() {
		try {
			Mockito.when(request.getSession()).thenReturn(httpSession);
			Mockito.when(response.getWriter()).thenReturn(out);
			Mockito.when(httpSession.getAttribute("usuarioIdentificado")).thenReturn(usuarioIdentificado);
			cacheTestServlet.doGet(request, response);
		} catch (ServletException | IOException e) {
			fail();
		}
	}
}
