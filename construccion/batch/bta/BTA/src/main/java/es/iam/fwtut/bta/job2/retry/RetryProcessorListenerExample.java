package es.iam.fwtut.bta.job2.retry;

import javax.batch.api.chunk.listener.RetryProcessListener;
import javax.inject.Named;

@Named
public class RetryProcessorListenerExample implements RetryProcessListener {
    @Override
    public void onRetryProcessException(Object item, Exception ex) throws Exception {
        System.out.println("MyRetryProcessorListener.onRetryProcessException");
    }
}
