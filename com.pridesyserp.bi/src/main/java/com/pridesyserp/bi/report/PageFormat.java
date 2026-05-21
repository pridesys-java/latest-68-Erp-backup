package com.pridesyserp.bi.report;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.constant.PageOrientation;
import net.sf.dynamicreports.report.constant.PageType;

import java.util.HashMap;
import java.util.Map;

public class PageFormat {
    private String pageOrientation;
    private String pageType;
    private JasperReportBuilder report;

    private PageFormat(PageFormatBuilder builder) {
        this.pageOrientation = builder.pageOrientation;
        this.pageType = builder.pageType;
        this.report = builder.report;
        buildPageFormat();
    }

    public static class PageFormatBuilder {
        private String pageOrientation;
        private String pageType;
        private JasperReportBuilder report;

        public PageFormatBuilder(JasperReportBuilder report) {
            this.report = report;
        }

        public PageFormatBuilder setPageOrientation(String pageOrientation) {
            this.pageOrientation = pageOrientation;
            return this;
        }

        public PageFormatBuilder setPageType(String pageType) {
            this.pageType = pageType;
            return this;
        }

        public PageFormat build() {
            return new PageFormat(this);
        }
    }

    private void buildPageFormat() {
        // Determine orientation
        PageOrientation orientation = pageOrientation.equalsIgnoreCase("LANDSCAPE")
                ? PageOrientation.LANDSCAPE
                : PageOrientation.PORTRAIT;

        // Map custom PageTypes to DynamicReports PageType
        Map<String, PageType> pageTypeMap = new HashMap<>();
        pageTypeMap.put("LETTER", PageType.LETTER);
        pageTypeMap.put("NOTE", PageType.NOTE);
        pageTypeMap.put("LEGAL", PageType.LEGAL);
        pageTypeMap.put("A0", PageType.A0);
        pageTypeMap.put("A1", PageType.A1);
        pageTypeMap.put("A2", PageType.A2);
        pageTypeMap.put("A3", PageType.A3);
        pageTypeMap.put("A4", PageType.A4);
        pageTypeMap.put("A5", PageType.A5);
        pageTypeMap.put("A6", PageType.A6);
        pageTypeMap.put("A7", PageType.A7);
        pageTypeMap.put("A8", PageType.A8);
        pageTypeMap.put("B0", PageType.B0);
        pageTypeMap.put("B1", PageType.B1);
        pageTypeMap.put("B2", PageType.B2);
        pageTypeMap.put("B3", PageType.B3);
        pageTypeMap.put("B4", PageType.B4);
        pageTypeMap.put("B5", PageType.B5);
        pageTypeMap.put("B6", PageType.B6);
        pageTypeMap.put("B7", PageType.B7);
        pageTypeMap.put("B8", PageType.B8);
        pageTypeMap.put("C0", PageType.C0);
        pageTypeMap.put("C1", PageType.C1);
        pageTypeMap.put("C2", PageType.C2);
        pageTypeMap.put("C3", PageType.C3);
        pageTypeMap.put("C4", PageType.C4);
        pageTypeMap.put("C5", PageType.C5);
        pageTypeMap.put("C6", PageType.C6);
        pageTypeMap.put("C7", PageType.C7);
        pageTypeMap.put("C8", PageType.C8);
        pageTypeMap.put("ARCH_E", PageType.ARCH_E);
        pageTypeMap.put("ARCH_D", PageType.ARCH_D);
        pageTypeMap.put("ARCH_C", PageType.ARCH_C);
        pageTypeMap.put("ARCH_B", PageType.ARCH_B);
        pageTypeMap.put("ARCH_A", PageType.ARCH_A);
        pageTypeMap.put("FLSA", PageType.FLSA);
        pageTypeMap.put("FLSE", PageType.FLSE);
        pageTypeMap.put("HALFLETTER", PageType.HALFLETTER);
        pageTypeMap.put("_11X17", PageType._11X17);
        pageTypeMap.put("LEDGER", PageType.LEDGER);

        // Default to A4 if not found
        PageType page = pageTypeMap.getOrDefault(this.pageType.toUpperCase(), PageType.A4);

        // Apply page format
        report.setPageFormat(page, orientation);
    }
}
