package com.pridesyserp.bi.report;

public class HtmlReportUtil {

	public static String getHtmlPageHeader() {
		StringBuilder header = new StringBuilder();
		header.append("<!DOCTYPE html> ");
		header.append("<html lang=\"en\"> ");
		header.append("<head> ");
		header.append("    <meta charset=\"UTF-8\"> ");
		header.append("    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\"> ");
		header.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"> ");
		header.append("    <title>ERP Hybrid Report</title> ");
		header.append("    <style> ");
		header.append("        body {color:black;} ");
		header.append(
				"        html, body, div, p, a, td, th, span, h1, h2, h3, h4, h5, h6, strong, b, i, u, li, ul, ol, sup, sub {font-size: 12pt;} ");
		header.append(
				"        table, th, td {border: 1px solid black;border-collapse: collapse;} th, td {padding: 5px;} ");
		header.append("        h1 {font-size: 2.5rem;} ");
		header.append("        h2 {font-size: 2rem;} ");
		header.append("        h3 {font-size: 1.75rem;} ");
		header.append("        h4 {font-size: 1.313rem;} ");
		header.append("        h5 {font-size: 1.25rem;} ");
		header.append("        h6 {font-size: .9rem;} ");
		header.append("        th {font-size: 13pt;} ");
		header.append("    </style> ");
		header.append("</head> ");
		header.append("<body> ");
		return header.toString();
	}

	public static String getHtmlPageFooter() {
		StringBuilder footer = new StringBuilder();
		footer.append("</body> ");
		footer.append("</html> ");
		return footer.toString();
	}

}
