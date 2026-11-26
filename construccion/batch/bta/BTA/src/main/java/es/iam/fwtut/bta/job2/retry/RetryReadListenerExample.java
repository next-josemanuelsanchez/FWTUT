package es.iam.fwtut.bta.job2.retry;

import javax.batch.api.chunk.listener.RetryReadListener;
import javax.inject.Named;

@Named
public class RetryReadListenerExample implements RetryReadListener {
    @Override
    public void onRetryReadException(Exception ex) throws Exception {
        System.out.println("Listener RetryWriter " + ex.getMessage());
    }
}
