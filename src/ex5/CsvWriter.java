package ex5;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.Writer;

public class CsvWriter {
	private static final String SEPARATOR = ",";
	private static final String QUOTE = "\"";


	public CsvWriter() {
	}

	public void write(String[][] lines) {
		for (String[] line : lines) {
			writeLine(line);
		}
	}

	private void writeLine(String[] fields) {
		try {
			System.out.write(formatLine(fields).getBytes());
			System.out.write(System.lineSeparator().getBytes());
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	String formatLine(String[] fields) {
		String[] formatted = new String[fields.length];
		for (int i = 0; i < fields.length; i++) {
			formatted[i] = formatField(fields[i]);
		}
		return String.join(SEPARATOR, formatted);
	}

	String formatField(String field) {
		return needsQuoting(field) ? quote(field) : field;
	}

	private boolean needsQuoting(String field) {
		return field.contains(SEPARATOR) || field.contains(QUOTE)
				|| field.contains("\n") || field.contains("\r");
	}

	private String quote(String field) {
		return QUOTE + field.replace(QUOTE, QUOTE + QUOTE) + QUOTE;
	}
}