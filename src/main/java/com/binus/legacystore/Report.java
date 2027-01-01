package com.binus.legacystore;

public abstract class Report {
	private static String DOUBLE = "====================================================";
	private static String SINGLE = "----------------------------------------------------\n";

	public final String generate() {
		StringBuilder sb = new StringBuilder();
		sb.append("\n").append(DOUBLE).append(title()).append(DOUBLE);
		sb.append("\n").append("Generated: ").append(new java.util.Date()).append("\n\n");
		appendSummary(sb);
		sb.append(detailTitle()).append(SINGLE);
		appendDetails(sb);
		sb.append(DOUBLE);
		return sb.toString();
	}

	protected abstract void appendDetails(StringBuilder sb);
	protected abstract String detailTitle();
	protected abstract void appendSummary(StringBuilder sb);
	protected abstract String title();
}
