package es.iam.fwtut.lbcore.neg.impl;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.inject.Inject;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.iam.fwtut.lbcore.dto.Clase;
import es.iam.fwtut.lbcore.neg.Servicio;
import es.iam.fwtut.lbcore.neg.ServicioAsincrono;
import es.iam.fwtut.lbcore.persistencia.dao.SaludoDao;
import es.iam.fwtut.lbcore.persistencia.entidades.SaludosEntity;
import es.iam.fwtut.lbcore.neg.EnvioMensajeAdapter;

public class ServicioImpl implements Servicio, ServicioAsincrono {

	@Inject
	private SaludoDao saludoDao;
	
	@Inject EnvioMensajeAdapter envioMensajeAdapter;

	private static final Logger LOG = LoggerFactory.getLogger(ServicioImpl.class);

	@Override
	public List<Clase> saludos() {
		LOG.info("Ejecutando el método de negocio saludos");
		List<Clase> resultado = new ArrayList<>();
		List<SaludosEntity> saludos = saludoDao.findAll();
		for (SaludosEntity saludo : saludos) {
			LOG.info("Procesando la entidad de BBDD: {} ", saludo);
			Clase claseAux = new Clase();
			claseAux.setId(saludo.getId());
			claseAux.setFecha(saludo.getFecha().atZone(ZoneId.systemDefault()));
			claseAux.setSaludo(saludo.getSaludo());
			claseAux.setUuidAleatorio(UUID.randomUUID().toString());
			resultado.add(claseAux);
		}
		return resultado;
	}

	@Override
	@Transactional
	public void crear(Clase nuevo){
		LOG.info("Ejecutando el método de negocio crear saludos");
		SaludosEntity newEntity = new SaludosEntity();
		newEntity.setFecha(nuevo.getFecha().toLocalDateTime());
		newEntity.setSaludo(nuevo.getSaludo());
		saludoDao.persist(newEntity);
	}
	
	@Override
	public Clase obtener (long id){
		LOG.info("Ejecutando el método de negocio obtener saludo");
		SaludosEntity saludo = saludoDao.findById(id);
		Clase claseAux = new Clase();
		claseAux.setId(saludo.getId());
		claseAux.setFecha(saludo.getFecha().atZone(ZoneId.systemDefault()));
		claseAux.setSaludo(saludo.getSaludo());
		claseAux.setUuidAleatorio(UUID.randomUUID().toString());
		return claseAux;
	}
	
	@Override
	public void crearAsincrono(Clase nuevo) {
		LOG.info("Ejecutando el método de negocio crear saludos asincronos");
		envioMensajeAdapter.enviarSaludo(nuevo);
		envioMensajeAdapter.enviarOtroSaludo(nuevo);
	}
	
}
