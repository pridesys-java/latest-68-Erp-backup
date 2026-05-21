package com.pridesyserp.bi.report;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.constant.ComponentPositionType;
import net.sf.dynamicreports.report.constant.SplitType;

import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;

import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.utils.AppUtils;

/**
 * Created by khiru on 8/17/2017.
 */
public class HeaderFooter {
	private JasperReportBuilder report;
	private Property property;

	private HeaderFooter(HeaderFooterBuilder builder) {
		this.report = builder.report;
		this.property = builder.property;
		buildHeaderAndFooter();
	}

	public static class HeaderFooterBuilder {
		private JasperReportBuilder report;
		private Property property;

		public HeaderFooterBuilder(JasperReportBuilder report, Property property) {
			this.report = report;
			this.property = property;
		}

		public HeaderFooter build() {
			return new HeaderFooter(this);
		}
	}

	private void buildHeaderAndFooter() {
		this.report.pageHeader(cmp.horizontalFlowList(this.property.getLogo(),

				cmp.verticalList(cmp.text(this.property.getCompanyName()).setStyle(Styles.FONT_HEADER),
						cmp.text(this.property.getCompanyAddressOne()).setStyle(Styles.ALIGNMENT_LEFT),
						cmp.text(this.property.getCompanyAddressTwo()).setStyle(Styles.ALIGNMENT_LEFT)))
				.setBaseGap(0).setStyle(Styles.PADDING_DEFAULT),
				cmp.horizontalFlowList(cmp.text(this.property.getReportName()).setStyle(Styles.REPORT_NAME_STYLE),
						cmp.text("From :" + this.property.getGlobalStartDate() + "     To :"
								+ this.property.getGlobalEndDate()).setStyle(Styles.DATE_STYLE)));
		this.report.setPageHeaderSplitType(SplitType.IMMEDIATE);

		this.report.pageFooter(cmp.text(this.property.getReportFooterOne()).setStyle(Styles.FONT_FOOTER),
				cmp.text(this.property.getReportFooterTwo()).setStyle(Styles.FONT_FOOTER).setHeight(10), cmp
						.horizontalFlowList(cmp.text(this.property.getUserId()).setStyle(Styles.FONT_FOOTER),
								cmp.text(AppUtils.getCurrentDateTime()).setStyle(Styles.FONT_FOOTER),
								cmp.pageXofY().setStyle(Styles.FONT_FOOTER).setStyle(Styles.BOLD_FONT_FOOTER)
										.setPositionType(ComponentPositionType.FLOAT),
								cmp.text(this.property.getReportFooterDev()).setStyle(Styles.FONT_FOOTER))
						.setStyle(Styles.FONT_FOOTER))
				.setPageFooterSplitType(SplitType.IMMEDIATE);
		this.report.setPageFooterStyle(Styles.PADDING_DEFAULT);
	}
}
