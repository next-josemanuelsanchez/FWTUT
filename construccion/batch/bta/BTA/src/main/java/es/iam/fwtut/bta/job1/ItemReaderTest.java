package es.iam.fwtut.bta.job1;

import java.io.Serializable;
import java.util.StringTokenizer;
import javax.batch.api.chunk.AbstractItemReader;
import javax.inject.Named;
import javax.batch.api.BatchProperty;
import javax.inject.Inject;

@Named
public class ItemReaderTest extends AbstractItemReader {

	@Inject
	@BatchProperty
	String[] parametroLista;

	@Inject
	@BatchProperty
	String parametro;

	private StringTokenizer tokens;

	@Override
	public void open(Serializable checkpoint) throws Exception {
		tokens = new StringTokenizer("1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19", ",");
	}

	@Override
	public InputRecord readItem() {
		if (tokens.hasMoreTokens()) {
			return new InputRecord(Integer.valueOf(tokens.nextToken()));
		}
		return null;
	}
}
