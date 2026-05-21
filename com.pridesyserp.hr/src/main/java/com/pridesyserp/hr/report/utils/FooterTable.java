package com.pridesyserp.hr.report.utils;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author khiru
 */
public class FooterTable extends PdfPageEventHelper {

    protected PdfPTable table;
    protected float tableHeight;
    private Boolean withoutEmpId;
    private Boolean withoutTag;
    private Boolean withoutDate;
    private String nls_erp_footer1;
    private String nls_erp_footer2;
    private final int NUMBER_OF_COLUMNS = 3;
    private static final Font F_FOOTER = FontFactory.getFont(FontFactory.HELVETICA, 8f);

    public FooterTable(String report_footer_1, String report_footer_2, String nls_erp_footer1, String nls_erp_footer2, String rep_footer_dev, float width, String userNo, Boolean withoutEmpId, Boolean withoutTag, Boolean withoutDate, Boolean banglaFooter) throws DocumentException, IOException {
        this.withoutEmpId = withoutEmpId;
        this.withoutTag = withoutTag;
        this.withoutDate = withoutDate;

        this.nls_erp_footer1 = nls_erp_footer1;
        this.nls_erp_footer2 = nls_erp_footer2;

        table = new PdfPTable(NUMBER_OF_COLUMNS);
        table.setLockedWidth(true);
        table.setTotalWidth(width);
        table.setHorizontalAlignment(Element.ALIGN_CENTER);

        if (banglaFooter) {
            PdfPCell C_FOOTER_1 = createBanglaFooterCell(nls_erp_footer1, NUMBER_OF_COLUMNS);
            table.addCell(C_FOOTER_1);

            PdfPCell C_FOOTER_2 = createBanglaFooterCell(nls_erp_footer2, NUMBER_OF_COLUMNS);
            table.addCell(C_FOOTER_2);
        } else {
            
            PdfPCell C_FOOTER_1 = createFooterCell(report_footer_1, NUMBER_OF_COLUMNS);
            table.addCell(C_FOOTER_1);

            PdfPCell C_FOOTER_2 = createFooterCell(report_footer_2, NUMBER_OF_COLUMNS);
            table.addCell(C_FOOTER_2);
        }

        userNo = (withoutEmpId) ? "" : userNo;
        rep_footer_dev = (withoutTag) ? "" : rep_footer_dev;

        PdfPCell C_USER_NO = createFooterCell(userNo, 1);
        table.addCell(C_USER_NO);

        PdfPCell C_FOOTER_DIV = createFooterCell(rep_footer_dev, 1);
        table.addCell(C_FOOTER_DIV);

        if (withoutDate) {
            table.addCell(createFooterCell("", 1));
        }
        if (!withoutDate) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-YY HH:mm:ss");
            String dateTime = sdf.format(new Date());
            PdfPCell C_DATE_TIME = createFooterCell(dateTime, 1);
            table.addCell(C_DATE_TIME);
        }

        tableHeight = table.getTotalHeight();
    }

    private PdfPCell createFooterCell(String text, int colspan) {
        Phrase phrase = new Phrase(text.trim(), F_FOOTER);
        PdfPCell cell = new PdfPCell(phrase);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setColspan(colspan);
        cell.setBorder(0);

        return cell;
    }

    private PdfPCell createBanglaFooterCell(String text, int colspan) throws DocumentException, IOException {

        FontFactory.register("/fonts/SUTOM__.TTF", "sutom_font");
        Font fontBangla = FontFactory.getFont("sutom_font", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);

        Phrase phrase = new Phrase(text.trim(), fontBangla);
        PdfPCell cell = new PdfPCell(phrase);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setColspan(colspan);
        cell.setBorder(0);

        return cell;
    }

    public float getTableHeight() {
        return tableHeight;
    }

    public void onEndPage(PdfWriter writer, Document document) {
        table.writeSelectedRows(0, -1, 0, 36, writer.getDirectContent());
    }

    public String getNls_erp_footer1() {
        return nls_erp_footer1;
    }

    public void setNls_erp_footer1(String nls_erp_footer1) {
        this.nls_erp_footer1 = nls_erp_footer1;
    }

    public String getNls_erp_footer2() {
        return nls_erp_footer2;
    }

    public void setNls_erp_footer2(String nls_erp_footer2) {
        this.nls_erp_footer2 = nls_erp_footer2;
    }

}
