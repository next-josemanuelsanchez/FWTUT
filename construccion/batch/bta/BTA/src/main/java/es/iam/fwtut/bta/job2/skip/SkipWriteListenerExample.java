package es.iam.fwtut.bta.job2.skip;

import java.util.List;

import javax.batch.api.chunk.listener.SkipWriteListener;
import javax.inject.Named;

import es.iam.fwtut.bta.dominio.job2.OutputRecordJob2;
@Named
public class SkipWriteListenerExample implements SkipWriteListener {
	private static final String LINEA_ERROR = "LINEA PROCESADA: Campo A69	Campo B69	Campo C69	Campo D69	Campo E69";
	
	@Override
    public void onSkipWriteItem(List list, Exception e) throws Exception {
        System.out.println("Saltando el elemento "+list);
        list.remove(new OutputRecordJob2(LINEA_ERROR));
    }
}
