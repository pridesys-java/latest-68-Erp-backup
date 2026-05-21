package com.pridesyserp.bi.constants;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pridesyserp.bi.dao.Bi1001Dao;
import com.pridesyserp.bi.dao.CommonDAO;
import com.pridesyserp.bi.dao.ReportDAO;
import com.pridesyserp.bi.report.Styles;
import com.pridesyserp.bi.service.BI1001Service;

import java.sql.Connection;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.DynamicReports;
import net.sf.dynamicreports.report.builder.component.ImageBuilder;
import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;

/**
 * Created by khirul on 8/13/2017.
 */
@Getter
public class Property {
	private static final Logger logger = LoggerFactory.getLogger(BI1001Service.class);

	// parameter
	private String userNo;
	private String userId;
	private String companyNo;
	private String templateNo;
	private String whereClause;

	// properties
	private String companyName;
	private String companyAddressOne;
	private String companyAddressTwo;
	private String reportFooterOne;
	private String reportFooterTwo;
	private String reportFooterDev;
	private String reportName;
	private String sourceSql;
	private String sourceName;
	private JSONArray groupList;
	private JSONArray cellList;
	private Connection connection = null;
	private JSONObject reportTemplete = null;
	private JSONObject companyInfo = null;
	private JSONObject reportProp = null;
	private ImageBuilder logo;
	private JasperReportBuilder report = DynamicReports.report();
	private String globalStartDate;
	private String globalEndDate;
	private final Bi1001Dao dao;

	private Property(PropertyBuilder builder, Bi1001Dao dao) {
		this.userNo = builder.userNo;
		this.companyNo = builder.companyNo;
		this.templateNo = builder.templateNo;
		this.whereClause = builder.whereClause;
		this.globalStartDate = builder.globalStartDate;
		this.globalEndDate = builder.globalEndDate;
		this.dao = dao;
		buildProperties();
	}

	public static class PropertyBuilder {
		private String userNo;
		private String companyNo;
		private String templateNo;
		private String whereClause;
		private String globalStartDate;
		private String globalEndDate;
		private Connection connection = null;

		public PropertyBuilder(String userNo, String companyNo, String templateNo) {
			this.userNo = userNo;
			this.companyNo = companyNo;
			this.templateNo = templateNo;
		}

		public PropertyBuilder(String userNo, String companyNo, String templateNo, Connection connection) {
			this.userNo = userNo;
			this.companyNo = companyNo;
			this.templateNo = templateNo;
			this.connection = connection;
		}

		public PropertyBuilder setWhereClause(String whereClause) {
			this.whereClause = whereClause;
			return this;
		}

		public PropertyBuilder setWhereClause(String whereClause, Connection connection) {
			this.whereClause = whereClause;
			this.connection = connection;
			return this;
		}

		public Property build() {
			return new Property(this, null);
		}

		public PropertyBuilder setDates(String startDate, String endDate) {
			this.globalStartDate = startDate;
			this.globalEndDate = endDate;
			return this;
		}
	}

	private void buildProperties() {
		try {
			buildTemplateProps();
			buildHeaderFooterParams();
			buildQuery();

		} catch (Exception ex) {

		}
	}

	private void buildTemplateProps() {
		this.reportTemplete = new JSONObject(dao.getReportTemplate(this.userNo, this.templateNo));
		this.reportProp = new JSONObject(reportTemplete.getString(JsonKeys.REPORT_PROPERTY));
		this.reportName = this.reportProp.getString(JsonKeys.REPORT_NAME);
		this.groupList = this.reportProp.getJSONArray(JsonKeys.GROUP_LIST);
		this.cellList = this.reportProp.getJSONArray(JsonKeys.CELL_LIST);
	}

	private void buildHeaderFooterParams() {
		JSONObject userProp = CommonDAO.getInstance().getUserId(connection, userNo);
		this.userId = userProp.get("INT_EMP_ID").toString();
		this.companyInfo = ReportDAO.getInstance().getCompanyInfo(this.connection, this.companyNo);
		this.logo = cmp.image(this.companyInfo.get(Keys.COMPANY_LOGO).toString()).setHeight(65).setWidth(15)
				.setStyle(Styles.PADDING_RIGHT);
		this.companyName = this.companyInfo.get(Keys.COMPANY_NAME).toString();
		this.companyAddressOne = this.companyInfo.get(Keys.COMPANY_ADDR1).toString();
		this.companyAddressTwo = this.companyInfo.get(Keys.COMPANY_ADDR2).toString();
		this.reportFooterOne = this.companyInfo.get(Keys.REP_FOOTER1).toString();
		this.reportFooterTwo = this.companyInfo.get(Keys.REP_FOOTER2).toString();
		this.reportFooterDev = this.companyInfo.get(Keys.REP_FOOTER_DEV).toString();
	}

	private void buildQuery() {
		this.sourceName = ReportDAO.getInstance().getSourceDetails(this.connection, this.templateNo);
		this.sourceSql = reportTemplete.getString(JsonKeys.TEMPLATE_SQL);
		this.sourceSql = sourceSql.replace(SqlConstants.SPACE_KEY, SqlConstants.SPACE_VALUE)
				.replace(SqlConstants.NEW_LINE_KEY, SqlConstants.NEW_LINE_VALUE);

		if (!this.whereClause.equals("")) {
			this.sourceSql = this.sourceSql.replace(SqlConstants.EXTRA_WHERE_KEY, whereClause);
		} else {
			this.sourceSql = this.sourceSql.replace(SqlConstants.EXTRA_WHERE_KEY, SqlConstants.EMPTY_WHERE_CONDITION);
		}

		this.sourceSql = this.sourceSql.replace(SqlConstants.SOURCE_NAME_KEY, this.sourceName);
		this.sourceSql = this.sourceSql.replaceAll(SqlConstants.LIKE_CLAUSE_START, "'%");
		this.sourceSql = this.sourceSql.replaceAll(SqlConstants.LIKE_CLAUSE_END, "%'");
	}

}
