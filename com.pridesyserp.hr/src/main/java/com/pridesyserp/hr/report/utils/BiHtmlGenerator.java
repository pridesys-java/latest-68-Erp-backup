package com.pridesyserp.hr.report.utils;

import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.itextpdf.text.Document;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerFontProvider;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.pridesyserp.core.dao.SpRepo;
import org.jsoup.Jsoup;
import org.apache.commons.text.StringEscapeUtils;

@Component
public class BiHtmlGenerator {

	@Autowired
	SpRepo spRepo;
	
	private boolean isBanglaPage = false;

	private String cleanHtml(String html) {
		if (html == null) return "";
		
		// Use Jsoup to fix structural issues (unclosed tags, etc.)
		org.jsoup.nodes.Document doc = Jsoup.parseBodyFragment(html);
		
		// Aggressively unwrap spans that contain br to avoid XMLWorker confusion
		for (org.jsoup.nodes.Element span : doc.select("span")) {
			if (span.select("br").size() > 0) {
				span.unwrap();
			}
		}
		
		doc.outputSettings().syntax(org.jsoup.nodes.Document.OutputSettings.Syntax.xml);
		doc.outputSettings().escapeMode(org.jsoup.nodes.Entities.EscapeMode.xhtml);
		doc.outputSettings().charset("UTF-8");
		
		String cleaned = doc.body().html();
		
		// Unescape entities to keep literal ANSI characters
		String finalHtmlContent = StringEscapeUtils.unescapeHtml4(cleaned);

		// DETECT if it's Bangla (Bijoy/ANSI) or English
		this.isBanglaPage = false;
		String assignedFontFamily = "Arial, sans-serif";
		if (finalHtmlContent.contains("‡") || finalHtmlContent.contains("©") || finalHtmlContent.contains("ª")
				|| finalHtmlContent.contains("†") || finalHtmlContent.contains("æ")
				|| finalHtmlContent.contains("wb‡qvM") || finalHtmlContent.contains("wbqvM")) {
			assignedFontFamily = "'SutonnyMJ', Arial, sans-serif";
			this.isBanglaPage = true;
		}
		
		return "<style>body { font-family: " + assignedFontFamily + "; font-size: 10pt; line-height: 1.2; } td, p, div, span { font-family: inherit; }</style>" + finalHtmlContent;
	}

	private void registerFonts(XMLWorkerFontProvider fontImp) {
		String[] fonts = {"SUTOM__.TTF", "SutonnyMJ-Bold.ttf", "SutonnyMJ-BoldItalic.ttf", "SutonnyMJ-Italic.ttf"};
		for (String fontName : fonts) {
			URL fontUrl = getClass().getResource("/fonts/" + fontName);
			if (fontUrl != null) {
				fontImp.register(fontUrl.toString(), "SutonnyMJ");
				fontImp.register(fontUrl.toString());
			} else {
				fontImp.register("/fonts/" + fontName, "SutonnyMJ");
			}
		}

		// Map standard fallback OS fonts
		String os = System.getProperty("os.name").toLowerCase();
		if (os.contains("win")) {
			fontImp.register("C:/Windows/Fonts/arial.ttf", "Arial");
			fontImp.register("C:/Windows/Fonts/times.ttf", "Times New Roman");
		} else {
			fontImp.register("/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf", "Arial");
		}
	}

	// ================= HTML GENERATOR =================
	public List<String> generateHtml(List<Map<String, Object>> empList, Map<String, String> fieldTypes,
			Map<String, Object> templateProps, boolean withoutEmpId, boolean withoutTag, boolean withoutDate) {

		List<String> pages = new ArrayList<>();

		String bodyTpl = Objects.toString(templateProps.get("TEMPLATE_BODY"), "");

		for (Map<String, Object> row : empList) {
			String body = bodyTpl;

			for (Map.Entry<String, Object> e : row.entrySet()) {
				String key = e.getKey();
				String value = e.getValue() == null ? "" : e.getValue().toString();

				if ((withoutEmpId && key.equalsIgnoreCase("EMP_ID"))
						|| (withoutTag && key.equalsIgnoreCase("PRIDESYS_TAG"))
						|| (withoutDate && key.equalsIgnoreCase("DATE"))) {
					value = "";
				}

				body = body.replace("##" + key + "##", value);
			}

			// Strip conflicting structural tags
			body = stripRootTags(body);

			pages.add(body);
		}

		return pages;
	}

	// ================= MULTI-PDF ENGINE LAYER =================
	public byte[] generateForMultiplePDF(List<String> htmlPages, String companyName, String companyAddr1,
			String companyAddr2, String footer1, String footer2, String devFooter, String pageType, String logo,
			String empId, Boolean withoutEmpId, Boolean blankHeader, Boolean blankFooter, Float headerMargin,
			Float footerMargin) throws Exception {

		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

		Rectangle pageSize = com.itextpdf.text.PageSize.A4;
		if (pageType != null && pageType.equalsIgnoreCase("LEGAL")) {
			pageSize = com.itextpdf.text.PageSize.LEGAL;
		} else if (pageType != null && pageType.equalsIgnoreCase("LETTER")) {
			pageSize = com.itextpdf.text.PageSize.LETTER;
		}

		float hMargin = headerMargin != null ? headerMargin : 0f;
		float fMargin = footerMargin != null ? footerMargin : 0f;

		HeaderTable headerEvent = new HeaderTable(companyName, companyAddr1, companyAddr2, logo);
		FooterTable footerEvent = new FooterTable(footer1, footer2, "", "", devFooter, pageSize.getWidth(), empId,
				withoutEmpId, false, false, false);

		// Match Yeasin project margins exactly
		float footerHeight = fMargin + footerEvent.getTableHeight();
		float headerHeight = hMargin + headerEvent.getTableHeight();

		Document document = new Document(pageSize, 36f, 36f, headerHeight, footerHeight);
		PdfWriter writer = PdfWriter.getInstance(document, outputStream);

		if (blankHeader != null && !blankHeader) {
			writer.setPageEvent(headerEvent);
		}
		if (blankFooter != null && !blankFooter) {
			writer.setPageEvent(footerEvent);
		}

		document.open();

		XMLWorkerHelper worker = XMLWorkerHelper.getInstance();
		XMLWorkerFontProvider fontImp = new XMLWorkerFontProvider(XMLWorkerFontProvider.DONTLOOKFORFONTS);

		registerFonts(fontImp);

		fontImp.setUseUnicode(true);

		for (int i = 0; i < htmlPages.size(); i++) {
			String currentPageHtml = htmlPages.get(i);
			
			if (i > 0) {
				document.newPage();
			}

			// Clean content page sections
			String cleanPageContent = stripRootTags(currentPageHtml);
			String cleaned = cleanHtml(cleanPageContent);

			InputStream is = new ByteArrayInputStream(cleaned.getBytes("UTF-8"));
			
			if (this.isBanglaPage) {
				worker.parseXHtml(writer, document, is, Charset.forName("UTF-8"), fontImp);
			} else {
				worker.parseXHtml(writer, document, is, Charset.forName("UTF-8"));
			}
		}

		writer.setPageEmpty(false);
		document.close();

		return outputStream.toByteArray();
	}

	private String stripRootTags(String input) {
		if (input == null)
			return "";

		return input.replaceAll("(?i)</?html[^>]*>", "").replaceAll("(?i)</?body[^>]*>", "")
				.replaceAll("(?i)</?head[^>]*>", "").replaceAll("(?i)<meta[^>]*>", "");
	}
}
