package com.pridesyserp.hr.report.utils;

import com.itextpdf.text.BadElementException;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.IOException;

/**
 *
 * @author khiru
 */
public class HeaderTable extends PdfPageEventHelper {

    protected PdfPTable table;
    protected float tableHeight;
    private String companyName;
    private String companyAddress1;
    private String companyAddress2;

    private static final Font F_COMPANY_NAME = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
    private static final Font F_HEADER = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL);

    public HeaderTable(String company_name, String company_addr1, String company_addr2, String logoUrl) {
        this.companyName = company_name;
        this.companyAddress1 = company_addr1;
        this.companyAddress2 = company_addr2;
        createTable();

        PdfPCell C_LOGO = createImageCell(logoUrl);

        Phrase P_CMP_NAME = new Phrase(company_name.trim(), F_COMPANY_NAME);
        PdfPCell C_COMPANY_NAME = new PdfPCell(P_CMP_NAME);
        C_COMPANY_NAME.setBorder(0);

        Phrase P_CMP_ADD_1 = new Phrase(company_addr1.trim(), F_HEADER);
        PdfPCell C_COMPANY_ADD_1 = new PdfPCell(P_CMP_ADD_1);
        C_COMPANY_ADD_1.setBorder(0);

        Phrase P_CMP_ADD_2 = new Phrase(company_addr2.trim(), F_HEADER);
        PdfPCell C_COMPANY_ADD_2 = new PdfPCell(P_CMP_ADD_2);
        C_COMPANY_ADD_2.setBorder(0);

        if (C_LOGO != null) { 
            table.addCell(C_LOGO);
        }
        table.addCell(C_COMPANY_NAME);
        table.addCell(C_COMPANY_ADD_1);
        table.addCell(C_COMPANY_ADD_2);
        tableHeight = table.getTotalHeight();
    }

    private void createTable() {
        table = new PdfPTable(2);
        table.setTotalWidth(400f);
        table.getDefaultCell().setFixedHeight(10f);
        table.setLockedWidth(true);
        float[] columnWidths = new float[]{50f, 300f};
        try {
            table.setWidths(columnWidths);
        } catch (DocumentException ex) {
            // Logger.getLogger(HeaderTable.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private PdfPCell createImageCell(String path) {
        Image img;
        PdfPCell cell = null;
        try {
            if (path != null && !path.isEmpty()) {
                if (path.startsWith("/")) {
                    java.net.URL url = getClass().getResource(path);
                    if (url != null) {
                        img = Image.getInstance(url);
                    } else {
                        img = Image.getInstance(path);
                    }
                } else {
                    img = Image.getInstance(path);
                }
                cell = new PdfPCell(img, true);
            } else {
                cell = new PdfPCell(new Paragraph(""));
            }
        } catch (BadElementException | IOException ex) {
            cell = new PdfPCell(new Paragraph(""));
        }
        if (cell != null) {
            cell.setBorder(0);
            cell.setFixedHeight(10f);
            cell.setRowspan(3);
            cell.setPaddingRight(8);
        }
        return cell;
    }

    public float getTableHeight() {
        return tableHeight;
    }

    public void onEndPage(PdfWriter writer, Document document) {
        table.writeSelectedRows(0, -1,
                document.left(),
                document.top() + ((document.topMargin() + tableHeight) / 2),
                writer.getDirectContent());
    }
}
