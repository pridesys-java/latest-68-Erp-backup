package com.pridesyserp.bi.report;

import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.report.CustomCell.CustomCellBuilder;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;

public class TabularReport {
    private JasperReportBuilder report;
    private Property property;

    private TabularReport(TabularReportBuilder builder) {
        this.report = builder.report;
        this.property = builder.property;
        buildTabularReport();
    }

    private void buildTabularReport() {
        new CustomCell.CustomCellBuilder(report).setCells(property.getGroupList()).setGroupColumnFlag(true).build();
        new CustomCell.CustomCellBuilder(report).setCells(property.getCellList()).build();
    }

    public static class TabularReportBuilder {
        private JasperReportBuilder report;
        private Property property;

        public TabularReportBuilder(JasperReportBuilder report, Property property) {
            this.report = report;
            this.property = property;
        }

        public TabularReport build() {
            return new TabularReport(this);
        }
    }
}
