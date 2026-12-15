package ex4;

public class Person {
	private String last;

	private String first;

	private String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getFML() {
		StringBuilder out = new StringBuilder();
		out.append(first);
		out.append(" ");
		out.append((middle == null) ? "" : middle + " ");
		out.append(last);
		return out.toString();
	}

	public String getLFM() {
		StringBuilder out = new StringBuilder();
		out.append(last);
		out.append(", ");
		out.append(first);
		out.append((middle == null) ? "" : " " + middle );
		return out.toString();
	}
}