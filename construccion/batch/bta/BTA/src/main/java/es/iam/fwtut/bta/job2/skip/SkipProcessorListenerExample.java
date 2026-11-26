package es.iam.fwtut.bta.job2.skip;

import javax.batch.api.chunk.listener.SkipProcessListener;
import javax.inject.Named;

import es.iam.fwtut.bta.dominio.job2.InputRecordJob2;

@Named
public class SkipProcessorListenerExample implements SkipProcessListener {
    @Override
    public void onSkipProcessItem(Object t, Exception e) throws Exception {
        System.out.println("SkipProcessorListenerExample: " + ((InputRecordJob2) t).getLine() + ", " + e.getMessage());
    }
}
