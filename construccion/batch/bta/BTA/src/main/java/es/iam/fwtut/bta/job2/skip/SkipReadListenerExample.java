package es.iam.fwtut.bta.job2.skip;

import javax.batch.api.chunk.listener.SkipReadListener;
import javax.inject.Named;

@Named
public class SkipReadListenerExample implements SkipReadListener {
    @Override
    public void onSkipReadItem(Exception e) throws Exception {
        System.out.println("SkipReadListenerExample: " + e.getMessage());
    }
}
