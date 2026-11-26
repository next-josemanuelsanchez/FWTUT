package es.iam.fwtut.bta.job2.retry;

import java.util.List;

import javax.batch.api.chunk.listener.RetryWriteListener;
import javax.inject.Named;

@Named
public class RetryWriteListenerExample implements RetryWriteListener {
	@Override
	public void onRetryWriteException(List<Object> items, Exception ex) throws Exception {
		System.out.println("Listener RetryWriter " + ex.getMessage());
	}
}
