package es.iam.fwtut.lbcore.neg;

import static org.junit.Assert.assertEquals;
import org.junit.Assert;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwtut.lbcore.dto.Clase;
import es.iam.fwtut.lbcore.neg.impl.ServicioImpl;
import es.iam.fwtut.lbcore.persistencia.dao.SaludoDao;
import es.iam.fwtut.lbcore.persistencia.entidades.SaludosEntity;

import es.iam.fwtut.lbcore.adaptadores.asincrono.EnvioMensajeAdapterBrokerDefaultImpl;

@RunWith(MockitoJUnitRunner.class)
public class ServicioTest {


    @InjectMocks
	private ServicioImpl servicio;
    
    @InjectMocks
	private EnvioMensajeAdapterBrokerDefaultImpl adapter;

    @Mock
    private SaludoDao saludoDao;

    @Test
	public void saludosTest()  {
        List<SaludosEntity> list = new ArrayList<>();
        SaludosEntity object = new SaludosEntity();
        object.setSaludo("Code");
        LocalDateTime time = LocalDateTime.now();
        object.setFecha(time);
        object.setId(1l);
        list.add(object);
        Mockito.when(saludoDao.findAll()).thenReturn(list);
        List<Clase> saludos = servicio.saludos();
        assertEquals(1, saludos.size());

	}
    
    @Test
    public void envioMensajesTest() {
    	try {
	    	Clase clase=new Clase();
	    	adapter.enviarSaludo(clase);
	    	adapter.enviarOtroSaludo(clase);
    	} catch (Exception e) {
    		Assert.fail();
    	}
    }
    
    @Test
    public void obtenerSaludoTest() {
    	Long id=new Long(1);
		SaludosEntity newEntity = new SaludosEntity();
		newEntity.setFecha(LocalDateTime.now());
		newEntity.setSaludo("Hola");
		Mockito.when(saludoDao.findById(id)).thenReturn(newEntity);
		Clase clase=servicio.obtener(id);
    	assertEquals("Hola",clase.getSaludo());
    }
}
