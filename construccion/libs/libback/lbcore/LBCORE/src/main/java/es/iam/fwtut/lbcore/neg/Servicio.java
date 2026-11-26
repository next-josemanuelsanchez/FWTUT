package es.iam.fwtut.lbcore.neg;

import java.util.List;
import es.iam.fwtut.lbcore.dto.Clase;


public interface Servicio {
	List<Clase> saludos();
	void crear(Clase nuevo);
	Clase obtener (long id);
}
