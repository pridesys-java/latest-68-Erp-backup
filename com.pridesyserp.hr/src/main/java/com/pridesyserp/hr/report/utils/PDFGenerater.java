package com.pridesyserp.hr.report.utils;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerFontProvider;
import com.itextpdf.tool.xml.XMLWorkerHelper;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.List;
import org.jsoup.Jsoup;
import org.apache.commons.text.StringEscapeUtils;

/**
 *
 * @author khiru
 */
public class PDFGenerater {

    private List<String> htmls;
    private HeaderTable header;
    private FooterTable footer;
    private Rectangle pageSize;
    private Boolean withoutHeader;
    private Boolean withoutFooter;
    private Boolean blankHeader;
    private float headerMargin;
    private Boolean blankFooter;
    private float footerMargin;
    private boolean isBangla = false;

    public PDFGenerater(List<String> htmls,
            String company_name,
            String company_addr1,
            String company_addr2,
            String report_footer_1,
            String report_footer_2,
            String rep_footer_dev,
            String pageType,
            String logo_url,
            String userNo, Boolean withoutHeader,
            Boolean withoutFooter,
            Boolean withoutEmpId,
            Boolean withoutTag,
            Boolean withoutDate,
            Boolean blankHeader,
            float headerMargin,
            Boolean blankFooter,
            float footerMargin,
            String nls_erp_footer1, //bangla footer
            String nls_erp_footer2,
            Boolean banglaFooter) throws DocumentException, IOException 
    {
        this.withoutHeader = withoutHeader;
        this.withoutFooter = withoutFooter;
        this.htmls = htmls;
        this.pageSize = PageSizeGenerator.getInstance().generateDocumentSize(pageType);
        this.header = new HeaderTable(company_name, company_addr1, company_addr2, logo_url);
        this.footer = new FooterTable(report_footer_1, report_footer_2, nls_erp_footer1, nls_erp_footer2, rep_footer_dev, pageSize.getWidth(), userNo, withoutEmpId, withoutTag, withoutDate, banglaFooter);
        this.blankHeader = blankHeader;
        this.headerMargin = headerMargin;
        this.blankFooter = blankFooter;
        this.footerMargin = footerMargin;
    }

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
        this.isBangla = false;
        String assignedFontFamily = "Arial, sans-serif";
        if (finalHtmlContent.contains("‡") || finalHtmlContent.contains("©") || finalHtmlContent.contains("ª")
                || finalHtmlContent.contains("†") || finalHtmlContent.contains("æ")
                || finalHtmlContent.contains("wb‡qvM") || finalHtmlContent.contains("wbqvM")) {
            assignedFontFamily = "'SutonnyMJ', Arial, sans-serif";
            this.isBangla = true;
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
    }

    public byte[] generatePDF() throws DocumentException, IOException {

        byte[] byteArray = null;
        PdfWriter writer = null;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        float headerHeight = headerMargin + header.getTableHeight();
        float footerHeight = footerMargin + footer.getTableHeight();
        Document document = new Document(pageSize, 36, 36, headerHeight, footerHeight);

        try {
            writer = PdfWriter.getInstance(document, outputStream);
            if (!blankHeader) {
                writer.setPageEvent(header);
            }
            if (!blankFooter) {
                writer.setPageEvent(footer);
            }
            document.open();
            XMLWorkerHelper worker = XMLWorkerHelper.getInstance();
            XMLWorkerFontProvider fontImp = new XMLWorkerFontProvider(XMLWorkerFontProvider.DONTLOOKFORFONTS);
            registerFonts(fontImp);
            fontImp.setUseUnicode(true);
            
            for (int i = 0; i < htmls.size(); i++) {
                String[] pageBreak = htmls.get(i).split("<!--NEW_PAGE-->");

                for( int k=0 ; k < pageBreak.length ; k++ ){
                    if( k > 0 ) document.newPage();
                    String cleaned = cleanHtml(pageBreak[k]);
                    InputStream is = new ByteArrayInputStream(cleaned.getBytes("UTF-8"));
                    
                    if (this.isBangla) {
                        worker.parseXHtml(writer, document, is, Charset.forName("UTF-8"), fontImp);
                    } else {
                        // For pure English, don't use the custom font provider to avoid metric issues
                        worker.parseXHtml(writer, document, is, Charset.forName("UTF-8"));
                    }
                }
                
                if (!isLastPage(i)) {
                    document.newPage();
                }
            }
            
            writer.setPageEmpty(false);
            document.close();
            byteArray = outputStream.toByteArray();
        } catch (Exception ex) {
             ex.printStackTrace();
        }
        return byteArray;
    }

    public byte[] generatePDF(String html) throws DocumentException, IOException {

        byte[] byteArray = null;
        PdfWriter writer = null;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        float headerHeight = headerMargin + header.getTableHeight();
        float footerHeight = footerMargin + footer.getTableHeight();
        Document document = new Document(pageSize, 36, 36, headerHeight, footerHeight);

        try {
            writer = PdfWriter.getInstance(document, outputStream);
            if (!blankHeader) {
                writer.setPageEvent(header);
            }
            if (!blankFooter) {
                writer.setPageEvent(footer);
            }
            document.open();
            XMLWorkerHelper worker = XMLWorkerHelper.getInstance();
            XMLWorkerFontProvider fontImp = new XMLWorkerFontProvider(XMLWorkerFontProvider.DONTLOOKFORFONTS);
            registerFonts(fontImp);
            fontImp.setUseUnicode(true);
            
            String[] pageBreak = html.split("<!--NEW_PAGE-->");

            for( int k=0 ; k < pageBreak.length ; k++ ){
                if( k > 0 ) document.newPage();
                String cleaned = cleanHtml(pageBreak[k]);
                InputStream is = new ByteArrayInputStream(cleaned.getBytes("UTF-8"));
                
                if (this.isBangla) {
                    worker.parseXHtml(writer, document, is, Charset.forName("UTF-8"), fontImp);
                } else {
                    worker.parseXHtml(writer, document, is, Charset.forName("UTF-8"));
                }
            }
            
            writer.setPageEmpty(false);
            document.close();
            byteArray = outputStream.toByteArray();
        } catch (Exception ex) {
             ex.printStackTrace();
        }
        return byteArray;
    }

    private boolean isLastPage(int i) {
        return htmls.size() - 1 == i;
    }
}
