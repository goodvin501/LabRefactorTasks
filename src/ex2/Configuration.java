package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;


	public int getValue(String valueString) throws ConfigurationException {
		int value;
		if (valueString == null) {
			throw new ConfigurationException("monitor interval");
		}
		value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException("monitor interval > 0");
		}
		return value;
	}

	public int getIntervaledValue(String valueString, int interval) throws ConfigurationException {
		int intervaled;
		intervaled = getValue(valueString);
		if ((intervaled % interval) != 0) {
			throw new ConfigurationException("duration % interval");
		}
		return intervaled;
	}

	// Long method and code duplication
	public void load(Properties props) throws ConfigurationException {
		String valueString;

		valueString = props.getProperty("interval");
		interval = getValue(valueString);

		valueString = props.getProperty("duration");
		duration = getIntervaledValue(valueString, interval);

		valueString = props.getProperty("departure");
		departure = getIntervaledValue(valueString, interval);
	}
}
