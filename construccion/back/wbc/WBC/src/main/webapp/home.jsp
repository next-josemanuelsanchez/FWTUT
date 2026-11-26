<%@page import="es.iam.fwiam.lbauthcode.dto.UsuarioIdentificado"%>
<html>
<head>
<title>Ejemplo de integraci&oacute;n WSO2 Aplicaci&oacute;n monol&iacute;tica</title>
</head>
<body>
Pagina inicial con usuario:
<br/>
<%= ((UsuarioIdentificado)session.getAttribute("usuarioIdentificado")).getNombreUsuario() %>
<br/>
<%= ((UsuarioIdentificado)session.getAttribute("usuarioIdentificado")).getAtributo("nombre") %>
<br/>
<%= ((UsuarioIdentificado)session.getAttribute("usuarioIdentificado")).getAtributo("apellido1") %>
<br/>
<%= ((UsuarioIdentificado)session.getAttribute("usuarioIdentificado")).getAtributo("apellido2") %>
<br/>
<%= ((UsuarioIdentificado)session.getAttribute("usuarioIdentificado")).getAtributo("correoElectronico") %>
</body>
</html>