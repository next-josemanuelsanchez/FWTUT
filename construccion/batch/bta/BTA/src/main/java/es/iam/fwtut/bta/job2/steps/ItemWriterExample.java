package es.iam.fwtut.bta.job2.steps;

import java.util.List;

import javax.batch.api.chunk.AbstractItemWriter;
import javax.inject.Named;

import es.iam.fwtut.bta.dominio.job2.OutputRecordJob2;


@Named
public class ItemWriterExample extends AbstractItemWriter {
    private static final String LINEA_ERROR = "LINEA PROCESADA: Campo A69	Campo B69	Campo C69	Campo D69	Campo E69";

    @Override
    public void writeItems(List<Object> list) {
    	
    	//Simulamos un error en una línea. La excepcion que se eleva está marcada como que permite continuar el proceso saltando el elemento
        if (list.contains(new OutputRecordJob2(LINEA_ERROR))) {
            System.out.println("Se eleva una excepción desde el ItemWriterExample");
            throw new UnsupportedOperationException();
        }

        System.out.println("Persistidos los cambios en: " + list);
    }
}
