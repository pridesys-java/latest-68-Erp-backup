package com.pridesyserp.bi.report;

import lombok.Getter;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.constant.SplitType;

import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;
import static net.sf.dynamicreports.report.builder.DynamicReports.stl;

import com.pridesyserp.bi.constants.JsonKeys;
import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.constants.ReportTypes;
import com.pridesyserp.bi.report.GroupAbove.GroupAboveBuilder;
import com.pridesyserp.bi.report.GroupLeft.GroupLeftBuilder;
import com.pridesyserp.bi.report.MultipleGroup.MultipleGroupBuilder;

public class DynamicReport {

	private String pageOriantation;
	private String pageType;
	private Property property;
	@Getter
	private JasperReportBuilder report;

	private DynamicReport(DynamicReportBuilder builder) {
		this.pageOriantation = builder.pageOriantation;
		this.pageType = builder.pageType;
		this.property = builder.property;
		this.report = property.getReport();
		buildDynamicReport();
	}

	private void buildDynamicReport() {
		try {
			String REPORT_TYPE = property.getReportProp().getString(JsonKeys.REPORT_TYPE);

			if (property.getCellList().length() == 0) {
				report.addSummary(cmp.text("NO DATA FOUND").setStyle(Styles.CENTER));
			} else if (REPORT_TYPE.equals(ReportTypes.GROUP_ABOVE) && property.getGroupList().length() > 0) {
				new GroupAbove.GroupAboveBuilder(report, property).build();
			} else if (REPORT_TYPE.equals(ReportTypes.GROUP_LEFT) && property.getGroupList().length() > 0) {
				new GroupLeft.GroupLeftBuilder(report, property).build();
			} else if (REPORT_TYPE.equals(ReportTypes.MULTIPLE_GROUP) && property.getGroupList().length() > 0) {
				new MultipleGroup.MultipleGroupBuilder(report, property).build();
			} else if (REPORT_TYPE.equals(ReportTypes.TABULAR) || property.getGroupList().length() == 0) {
				new TabularReport.TabularReportBuilder(report, property).build();
			}

			report.setShowColumnTitle(true);
			report.setColumnTitleStyle(Styles.C_HEADER_STYLE);
			report.noData(cmp.text("NO DATA FOUND").setStyle(Styles.CENTER));
			report.highlightDetailEvenRows();
			report.setColumnStyle(Styles.CELL_CENTER);
			report.setDataSource(property.getSourceSql(), property.getConnection());
			report.setTextStyle(stl.style(stl.pen1Point()));
			report.setNoDataSplitType(SplitType.IMMEDIATE);
			report.setDetailSplitType(SplitType.PREVENT);

			new PageFormat.PageFormatBuilder(report).setPageOrientation(pageOriantation).setPageType(pageType).build();
		} catch (Exception ex) {
			throw new IllegalArgumentException(ex.getMessage());
		}
	}

	public static class DynamicReportBuilder {
		private String pageOriantation;
		private String pageType;
		private Property property;

		public DynamicReportBuilder(Property property) {
			this.property = property;
		}

		public DynamicReportBuilder setPageOriantation(String pageOriantation) {
			this.pageOriantation = pageOriantation;
			return this;
		}

		public DynamicReportBuilder setPageType(String pageType) {
			this.pageType = pageType;
			return this;
		}

		public DynamicReport build() {
			return new DynamicReport(this);
		}
	}
}
