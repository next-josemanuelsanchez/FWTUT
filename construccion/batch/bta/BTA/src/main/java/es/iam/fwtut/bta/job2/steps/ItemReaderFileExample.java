package es.iam.fwtut.bta.job2.steps;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;

import javax.batch.api.chunk.AbstractItemReader;
import javax.inject.Named;

import es.iam.fwtut.bta.dominio.job2.InputRecordJob2;

@Named
public class ItemReaderFileExample extends AbstractItemReader {

//	@Inject
//	private JobContext jobCtx;
	
	int recordNumber = 0;
	private BufferedReader reader = null;
	private static int retry = 0;

	@Override
	public Object readItem() throws Exception {
		String line = reader.readLine();
		if (line == null) {
			return null;
		} else {
			recordNumber++;
			if (recordNumber == 10 && retry  <= 3) { //simulamos un error recuperale mediante reintentos
				retry++;
				throw new IllegalArgumentException("Error en el item 10");
			}
			return new InputRecordJob2(line);
		}
	}

	@Override
	public void open(Serializable checkpoint) throws Exception {
		if (checkpoint != null) {
			recordNumber = (Integer) checkpoint;
		}
		InputStream fis = this.getClass().getClassLoader().getResourceAsStream("datos_job2.txt");
		reader =  new BufferedReader(new InputStreamReader(fis));
		// Avance del cursor para los procesos de reintentos. No es una forma óptima.
		for (int i = 0; i < recordNumber; i++) {
			reader.readLine();
		}
	}

	@Override
	public void close() throws Exception {
		reader.close();
	}

	@Override
	public Serializable checkpointInfo() throws Exception {
		return recordNumber;
	}

}
