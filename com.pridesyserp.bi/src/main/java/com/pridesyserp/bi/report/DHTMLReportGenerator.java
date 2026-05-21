package com.pridesyserp.bi.report;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pridesyserp.bi.constants.JsonKeys;
import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.constants.ReportTypes;
import com.pridesyserp.bi.utils.AppUtils;
import com.pridesyserp.bi.utils.ParserUtil;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.*;
import org.jsoup.nodes.Document;
import org.xhtmlrenderer.layout.SharedContext;
import org.xhtmlrenderer.pdf.ITextRenderer;
import org.jsoup.Jsoup;

/**
 * @author Sarker
 */
public class DHTMLReportGenerator {

	private Connection connection;
	private Property property;
	private JSONObject reportProp;
	private JSONArray GROUP_LIST;
	private JSONArray CELL_LIST;
	private JSONArray dataArray;
	private String SOURCE_SQL;
	private String REPORT_TYPE;
	private List<String> COLUMNS;
	private Map<String, String> CAPTIONS;
	private ResultSetMetaData metadata;
	private ResultSet resultSet;
	private PreparedStatement preparedStatement;
	private String pageOrientation;
	private String reportName;
	private String FILE_FORMAT;
	private String tableGridStr;
	private int totalReportColumns;

	public DHTMLReportGenerator(Property property, String sql, String fileFormat)
			throws IOException, JSONException, SQLException {
		this.connection = connection;
		this.property = property;
		this.reportProp = property.getReportProp();
		this.GROUP_LIST = reportProp.getJSONArray(JsonKeys.GROUP_LIST);
		this.CELL_LIST = reportProp.getJSONArray(JsonKeys.CELL_LIST);
		this.REPORT_TYPE = reportProp.getString(JsonKeys.REPORT_TYPE);
		this.FILE_FORMAT = fileFormat;
		this.SOURCE_SQL = sql;
		this.COLUMNS = new ArrayList<String>();
		this.CAPTIONS = new HashMap<String, String>();
		this.reportName = reportProp.getString(JsonKeys.REPORT_NAME);
		this.preparedStatement = connection.prepareStatement(SOURCE_SQL);
		this.resultSet = preparedStatement.executeQuery();// close
	}

	public String generate() throws Exception {
		try {
			System.out.println("START");
			generateTableGrid();
			resultSet.close();
			System.out.println("DONE");
			resultSet.close();

			if (!FILE_FORMAT.equalsIgnoreCase(FileFormats.PREVIEW)) {
				this.tableGridStr = HtmlReportUtil.getHtmlPageHeader() + this.tableGridStr
						+ HtmlReportUtil.getHtmlPageFooter();
			}

			return this.tableGridStr;
		} catch (Exception ex) {
			throw new Exception(ex.getMessage());
		}
	}

	public byte[] generateByteArray() throws Exception {
		String resp = generate();
		return resp.getBytes(StandardCharsets.UTF_8);
	}

	public Document getDocument(String inputHTML) {
		Document document = Jsoup.parse(inputHTML, "UTF-8");
		document.outputSettings().syntax(Document.OutputSettings.Syntax.xml);
		return document;
	}

	public byte[] generatePdf() {

		try {
			String inputHTML = generate();
			Document doc = getDocument(inputHTML);
			String outputPdf = "/tmp/" + UUID.randomUUID() + ".pdf";

			OutputStream outputStream = new FileOutputStream(outputPdf);
			ITextRenderer renderer = new ITextRenderer();
			SharedContext sharedContext = renderer.getSharedContext();
			sharedContext.setPrint(true);
			sharedContext.setInteractive(false);
			renderer.setDocumentFromString(doc.html());
			renderer.layout();
			renderer.createPDF(outputStream);

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			baos.writeTo(outputStream);

			return baos.toByteArray();

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return null;
	}

	private void generateTableGrid() {
		tableGridStr = "";

		try {
			dataArray = ParserUtil.toJsonArray(this.resultSet);
		} catch (Exception ex) {
			ex.printStackTrace();
			dataArray = new JSONArray();
		}

		int dLen = dataArray.length();
		int gLen = GROUP_LIST.length();
		int cLen = CELL_LIST.length();

		if (FILE_FORMAT.equalsIgnoreCase(FileFormats.PREVIEW))
			dLen = 10;

		/* ----- COUNT GRID REPORT COLUMN - START ----- */
		if (REPORT_TYPE.equalsIgnoreCase(ReportTypes.GROUP_LEFT) && GROUP_LIST.length() > 0) {
			totalReportColumns = totalReportColumns + GROUP_LIST.length();
		}

		for (int c = 0; c < cLen; c++) {
			if (AppUtils.getBoolean(CELL_LIST.getJSONObject(c).toMap(), "isActive")) {
				totalReportColumns += 1;
			}
		}
		/* ----- COUNT GRID REPORT COLUMN - END ----- */

		if (!FILE_FORMAT.equalsIgnoreCase(FileFormats.PREVIEW)) {
			tableGridStr += genReportHeader();
		}

		if (!FILE_FORMAT.equalsIgnoreCase(FileFormats.PREVIEW)) {
			tableGridStr += "<table width='100%'><tr style='border: 0px;'><td style='border: 0px;' colspan='"
					+ totalReportColumns + "'> <b style='float:left;'>" + property.getReportName()
					+ "</b>  <b style='float:right;'>From: " + property.getGlobalStartDate()
					+ "&nbsp;&nbsp;&nbsp;&nbsp;To: " + property.getGlobalEndDate() + "</b> </td></tr>";
		}

		tableGridStr += "<table id='footerTable' width='100%'><thead>";

		// generate table/grid header row, if group left is available
		tableGridStr += "<tr style='background: #EAEAEA;'>";
		if (REPORT_TYPE.equalsIgnoreCase(ReportTypes.GROUP_LEFT) && GROUP_LIST.length() > 0) {
			for (int g = 0; g < gLen; g++) {
				Map<String, Object> grp = GROUP_LIST.getJSONObject(g).toMap();
				String styles = "width: "
						+ (AppUtils.getInt(grp, "weight") > 0 ? AppUtils.getInt(grp, "weight") + "px;" : "auto;")
						+ " text-align:"
						+ (AppUtils.getString(grp, "horizontalAlignment").equalsIgnoreCase("RIGHT") ? "right" : "left");
				tableGridStr += "<th style='" + styles + "' class='ui-resizable-handle ui-resizable-e'>"
						+ (AppUtils.getString(grp, "caption").trim().isEmpty() ? AppUtils.getString(grp, "col")
								: AppUtils.getString(grp, "caption"))
						+ "<div class='ui-resizable-handle ui-resizable-e' style='z-index: 90;'></div></th>";
			}
		}

		// generate table/grid header row
		for (int c = 0; c < cLen; c++) {
			Map<String, Object> cell = CELL_LIST.getJSONObject(c).toMap();

			if (AppUtils.getBoolean(cell, "isActive")) {
				String styles = "width: "
						+ (AppUtils.getInt(cell, "weight") > 0 ? AppUtils.getInt(cell, "weight") + "px;" : "auto;")
						+ " text-align:"
						+ (AppUtils.getString(cell, "horizontalAlignment").equalsIgnoreCase("RIGHT") ? "right"
								: "left");
				tableGridStr += "<th style='" + styles
						+ "' class='ui-resizable-handle ui-resizable-e'><div class='some-handle'>"
						+ (AppUtils.getString(cell, "caption").trim().isEmpty() ? AppUtils.getString(cell, "col")
								: AppUtils.getString(cell, "caption"))
						+ "</div><div class='ui-resizable-handle ui-resizable-e' style='z-index: 90;'></div></th>";
			}
		}

		tableGridStr += "</tr></thead><tbody>";
		boolean showFooterSummary = false;

		try {

			String groupTitle = "";

			for (int d = 0; d < dLen; d++) {
				Map<String, Object> row = dataArray.getJSONObject(d).toMap();

				String rowStyles = (d % 2 == 0) ? "background: #FFFFFF;" : "background: #E9E9E9;";

				if (REPORT_TYPE.equalsIgnoreCase(ReportTypes.GROUP_ABOVE) && GROUP_LIST.length() > 0) {
					for (int g = 0; g < gLen; g++) {
						Map<String, Object> grp = GROUP_LIST.getJSONObject(g).toMap();

						String GC_COL_NAME = AppUtils.getString(grp, "name");
						String tmpGroupName = AppUtils.getString(row, GC_COL_NAME);

						if (d == 0 && groupTitle.isEmpty()) { // if first row
							String styles = " background: #C0C0C0; text-align:"
									+ (AppUtils.getString(grp, "horizontalAlignment").equalsIgnoreCase("RIGHT")
											? "right"
											: "left");
							tableGridStr += "<tr><th colspan='" + totalReportColumns + "' style='" + styles + "'>"
									+ (AppUtils.getString(grp, "caption").trim().isEmpty()
											? AppUtils.getString(grp, "name")
											: AppUtils.getString(grp, "caption"))
									+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + tmpGroupName + "</th></tr>";
							groupTitle = tmpGroupName + "";
						}

						if (d > 0 && !groupTitle.equalsIgnoreCase(tmpGroupName)) {
							String styles = " background: #C0C0C0; text-align:"
									+ (AppUtils.getString(grp, "horizontalAlignment").equalsIgnoreCase("RIGHT")
											? "right"
											: "left");
							tableGridStr += "<tr><th colspan='" + totalReportColumns + "' style='" + styles + "'>"
									+ (AppUtils.getString(grp, "caption").trim().isEmpty()
											? AppUtils.getString(grp, "name")
											: AppUtils.getString(grp, "caption"))
									+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + tmpGroupName + "</th></tr>";
							groupTitle = tmpGroupName + "";
						}

					}

					tableGridStr += "<tr style='" + rowStyles + "'>";

				} else if (REPORT_TYPE.equalsIgnoreCase(ReportTypes.GROUP_LEFT) && GROUP_LIST.length() > 0) {

					tableGridStr += "<tr style='" + rowStyles + "'>";

					int rowSpan = 0;
					for (int g = 0; g < gLen; g++) {
						Map<String, Object> grp = GROUP_LIST.getJSONObject(g).toMap();

						String GC_COL_NAME = AppUtils.getString(grp, "name");
						String tmpGroupName = AppUtils.getString(row, GC_COL_NAME);
						String styles = "text-align:"
								+ (AppUtils.getString(grp, "horizontalAlignment").equalsIgnoreCase("RIGHT") ? "right"
										: "left");

						if (!groupTitle.equalsIgnoreCase(tmpGroupName)) {
							groupTitle = tmpGroupName + "";

							for (int zz = 0; zz < dLen; zz++) {
								Map<String, Object> zzRow = dataArray.getJSONObject(zz).toMap();
								if (AppUtils.getString(zzRow, GC_COL_NAME).equalsIgnoreCase(tmpGroupName)) {
									rowSpan++; // if group value is same then just increase the row span value
								} else {
									if (rowSpan > 0)
										break;
								}
							}

							tableGridStr += "<td rowspan='" + rowSpan + "' style='" + styles + "' >" + groupTitle
									+ "</td>";

						} else {
							tableGridStr += ""; // skip the col of that row

						}

					}

				} else {
					tableGridStr += "<tr style='" + rowStyles + "'>";

				}

				for (int c = 0; c < cLen; c++) {
					Map<String, Object> cell = CELL_LIST.getJSONObject(c).toMap();
					String styles = "width: " + AppUtils.getInt(cell, "weight") + "px; text-align:"
							+ (AppUtils.getString(cell, "horizontalAlignment").equalsIgnoreCase("RIGHT") ? "right"
									: "left");
					String COL_NAME = AppUtils.getString(cell, "col");
					String totalField = AppUtils.getString(cell, "total");
					String COL_VALUE = AppUtils.getString(row, COL_NAME);

					if (totalField.equalsIgnoreCase("SUM")) {
						double total = AppUtils.getDouble(cell, "SUM");
						total += AppUtils.toDouble(COL_VALUE);
						CELL_LIST.getJSONObject(c).put("SUM", total);
						showFooterSummary = true;

					} else if (totalField.equalsIgnoreCase("COUNT")) {
						int count = AppUtils.getInt(cell, "COUNT");
						count += 1;
						CELL_LIST.getJSONObject(c).put("COUNT", count);
						showFooterSummary = true;
					}

					tableGridStr += "<td style='" + styles + "'>" + COL_VALUE + "</td>";
				}
				tableGridStr += "</tr>";

			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		tableGridStr += "</tr>";

		if (showFooterSummary)
			tableGridStr += getFooterSummaryData();

		tableGridStr += "</tbody></table>";
	}

	private String getFooterSummaryData() {
		int cLen = CELL_LIST.length();
		int colSpan = 0, lastPrintIndex = 0;

		if (REPORT_TYPE.equalsIgnoreCase(ReportTypes.GROUP_LEFT) && GROUP_LIST.length() > 0) {
			colSpan = colSpan + GROUP_LIST.length();
		}

		String sumRow = "<tr style='background: #EAEAEA;'>";
		for (int c = 0; c < cLen; c++) {
			Map<String, Object> cell = CELL_LIST.getJSONObject(c).toMap();

			if (cell.containsKey("SUM")) {
				String styles = "width: " + AppUtils.getInt(cell, "weight") + "px; text-align:"
						+ (AppUtils.getString(cell, "horizontalAlignment").equalsIgnoreCase("RIGHT") ? "right"
								: "left");

				if (colSpan > 0) {
					sumRow += "<td colspan='" + colSpan + "'></td>";
					colSpan = 0;
				}
				sumRow += "<td style='" + styles + "'>SUM: " + AppUtils.getDouble(cell, "SUM") + "</td>";
				lastPrintIndex = c;

			} else if (cell.containsKey("COUNT")) {
				String styles = "width: " + AppUtils.getInt(cell, "weight") + "px; text-align:"
						+ (AppUtils.getString(cell, "horizontalAlignment").equalsIgnoreCase("RIGHT") ? "right"
								: "left");

				if (colSpan > 0) {
					sumRow += "<td colspan='" + colSpan + "'></td>";
					colSpan = 0;
				}
				sumRow += "<td style='" + styles + "'>COUNT: " + AppUtils.getInt(cell, "COUNT") + "</td>";
				lastPrintIndex = c;

			} else {
				colSpan++;
			}
		}

		if (lastPrintIndex < (cLen - 1)) {
			sumRow += "<td colspan='" + ((cLen - 1) - lastPrintIndex) + "'></td>";
		}

		sumRow += "</tr>";

		return sumRow;
	}

	private String genReportHeader() {
		String header = "<table class='noborder' width='100%' style='margin-bottom:10px;'><tbody>"
				+ "<tr style='border: 0px;'>"
				+ "<td style='border: 0px;width:130px;' rowspan='3'> <img style='width:130px; height:130px;' src='data:image/jpeg;base64, ' alt='' /> </td>"
				+ "<td style='border: 0px;' colspan='" + (totalReportColumns - 1) + "'> <h1>"
				+ this.property.getCompanyName() + "</h1> </td>" + "</tr>"
				+ "<tr style='border: 0px;'><td style='border: 0px;' colspan='" + (totalReportColumns - 1) + "'> <h4>"
				+ this.property.getCompanyAddressOne() + "</h4> </td>"
				+ "<tr style='border: 0px;'><td style='border: 0px;' colspan='" + (totalReportColumns - 1) + "'> <h4>"
				+ this.property.getCompanyAddressTwo() + "</h4> </td>" + "</tr>" + "</tbody>" + "</table>";

		return header;
	}

	public void setPageOrientation(String pageOrientation) {
		this.pageOrientation = pageOrientation;
	}

}
