package es.iam.fwtut.bta.job2.steps;

import javax.batch.api.chunk.ItemProcessor;
import javax.inject.Named;

import es.iam.fwtut.bta.dominio.job2.InputRecordJob2;
import es.iam.fwtut.bta.dominio.job2.OutputRecordJob2;

@Named
public class ItemProcessorExample implements ItemProcessor {

    @Override
    public Object processItem(Object t) {
        System.out.println("Procesando elemento: " + t);

        return new OutputRecordJob2("LINEA PROCESADA: "+((InputRecordJob2) t).getLine());
    }
}
