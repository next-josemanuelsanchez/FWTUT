package es.iam.fwtut.rso.util;

import es.iam.fwtut.lbcore.dto.Clase;
import es.iam.fwtut.lbintegracion.dominio.ServicioDTO;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class RsoUtilities {
	
	private RsoUtilities() {
		super();
	}
	
	public static ServicioDTO generarServicioDTO(Clase clase) {
	  ServicioDTO servDTO = new ServicioDTO();
      servDTO.setId(clase.getId());
      servDTO.setAnyo(clase.getFecha().getYear());
      servDTO.setMes(clase.getFecha().getMonthValue());
      servDTO.setDia(clase.getFecha().getDayOfMonth());
      servDTO.setUuidAleatorio(clase.getUuidAleatorio());
      return servDTO;
    }
	
	public static Clase generarClase(ServicioDTO dto) {
		Clase entradaNegocio = new Clase();
	    entradaNegocio.setSaludo(dto.getSaludo());
	    ZonedDateTime fecha = ZonedDateTime.of(dto.getAnyo(), dto.getMes(), dto.getDia(), 10, 0, 0, 0, ZoneId.systemDefault());
	    entradaNegocio.setFecha(fecha);
	    return entradaNegocio;
	}
}