package es.iam.fwtut.bta.job1;

import javax.batch.api.chunk.ItemProcessor;
import javax.inject.Named;

@Named
public class ItemProcessorTest implements ItemProcessor {

    @Override
    public OutputRecord processItem(Object t) {
        System.out.println("processItem: " + t);

        return (((InputRecord) t).getId() % 2 == 0) ? null : new OutputRecord(((InputRecord) t).getId() * 2);
    }
}
