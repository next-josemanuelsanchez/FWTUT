package es.iam.fwtut.bta.dominio.job2;

import java.io.Serializable;

public class OutputRecordJob2 implements Serializable {
	private String line;

	public OutputRecordJob2(String line) {
		this.line = line;
	}

	public String getLine() {
		return line;
	}

	public void setLine(String line) {
		this.line = line;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((line == null) ? 0 : line.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OutputRecordJob2 other = (OutputRecordJob2) obj;
		if (line == null) {
			if (other.line != null)
				return false;
		} else if (!line.equals(other.line))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "OutputRecordJob2 [line=" + line + "]";
	}
}
