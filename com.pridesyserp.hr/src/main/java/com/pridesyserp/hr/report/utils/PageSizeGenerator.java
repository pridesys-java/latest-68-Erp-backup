package com.pridesyserp.hr.report.utils;

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;

/**
 *
 * @author khiru
 */
public class PageSizeGenerator {

    private static PageSizeGenerator docGenerator;
    private Rectangle pageSize;

    private PageSizeGenerator() {
    }

    public static PageSizeGenerator getInstance() {
        if (docGenerator == null) {
            docGenerator = new PageSizeGenerator();
        }
        return docGenerator;
    }

    public Rectangle generateDocumentSize(String size) {
        if (size.equals("LETTER")) {
            pageSize = PageSize.LETTER;
        } else if (size.equals("NOTE")) {
            pageSize = PageSize.NOTE;
        } else if (size.equals("LEGAL")) {
            pageSize = PageSize.LEGAL;
        } else if (size.equals("A0")) {
            pageSize = PageSize.A0;
        } else if (size.equals("A1")) {
            pageSize = PageSize.A1;
        } else if (size.equals("A2")) {
            pageSize = PageSize.A2;
        } else if (size.equals("A3")) {
            pageSize = PageSize.A3;
        } else if (size.equals("A4")) {
            pageSize = PageSize.A4;
        } else if (size.equals("A5")) {
            pageSize = PageSize.A5;
        } else if (size.equals("A6")) {
            pageSize = PageSize.A6;
        } else if (size.equals("A7")) {
            pageSize = PageSize.A7;
        } else if (size.equals("A8")) {
            pageSize = PageSize.A8;
        } else {
            pageSize = PageSize.A4;
        }

        return pageSize;
    }
}
