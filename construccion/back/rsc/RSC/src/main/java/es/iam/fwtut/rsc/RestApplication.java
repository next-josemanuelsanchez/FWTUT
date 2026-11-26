package es.iam.fwtut.rsc;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeIn;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeType;
import org.eclipse.microprofile.openapi.annotations.security.SecurityScheme;
/**
 *
 */
@ApplicationPath("api-saludos/v1")
@SecurityScheme(description = "Oauth access token", 
	in = SecuritySchemeIn.HEADER, 
	type = SecuritySchemeType.HTTP, 
	scheme = "bearer", 
	bearerFormat = "JWT", 
	securitySchemeName = "oauthJwt"
)
public class RestApplication extends Application {
}
