package com.pridesyserp.bi.report;

import lombok.Getter;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.DynamicReports;
import net.sf.dynamicreports.report.builder.FieldBuilder;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.subtotal.AggregationSubtotalBuilder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pridesyserp.bi.constants.AggregationOperationTypes;
import com.pridesyserp.bi.constants.Alignments;
import com.pridesyserp.bi.constants.DataTypes;
import com.pridesyserp.bi.constants.JsonKeys;

import static net.sf.dynamicreports.report.builder.DynamicReports.col;
import static net.sf.dynamicreports.report.builder.DynamicReports.type;

/**
 * Created by khirul on 8/19/2017.
 */
public class CustomCell {

	private JSONObject cell;

	private FieldBuilder<String> field;

	private JasperReportBuilder report;

	private JSONArray cells;

	private JSONArray groupCells;

	@Getter
	private boolean isGroupColumns;

	@Getter
	private String caption;

	@Getter
	private String weight;

	@Getter
	private String columnName;

	@Getter
	private String dataType;

	@Getter
	private boolean dateTimeFlag;

	@Getter
	private String horizontalAlignment;

	@Getter
	private String operationType;

	@Getter
	private boolean isActive;

	@Getter
	private String subGroupType;

	@Getter
	private TextColumnBuilder column;

	private CustomCell(CustomCellBuilder builder) {
		cell = builder.cell;
		field = builder.field;
		report = builder.report;
		cells = builder.cells;
		groupCells = builder.groupCells;
		isGroupColumns = builder.isGroupColumn;
		builidCustomCells();
	}

	private void builidCustomCells() {
		if (cells != null) {
			addCells();
		} else {
			buildProperties();
			buildColumnType();
			setColumndWidth();
			setAlignment();
			addAggrField();
		}
	}

	private void buildProperties() {
		isActive = cell.has(JsonKeys.IS_ACTIVE) && cell.getBoolean(JsonKeys.IS_ACTIVE);
		columnName = cell.has(JsonKeys.COL) ? cell.getString(JsonKeys.COL) : cell.getString(JsonKeys.NAME);
		dataType = cell.has(JsonKeys.COL_TYPE) ? cell.getString(JsonKeys.COL_TYPE) : DataTypes.VARCHAR2;

		if (cell.has(JsonKeys.CAPTION) && !cell.getString(JsonKeys.CAPTION).equals("")) {
			caption = cell.getString(JsonKeys.CAPTION);
		} else if (cell.has(JsonKeys.NAME) && !cell.getString(JsonKeys.NAME).equals("")) {
			caption = cell.getString(JsonKeys.NAME);
		} else {
			caption = cell.getString(JsonKeys.COL);
		}

		horizontalAlignment = cell.get(JsonKeys.HORIZONTAL_ALIGNMENT).toString();
		operationType = cell.has(JsonKeys.TOTAL) ? cell.get(JsonKeys.TOTAL).toString() : "";
		dateTimeFlag = isDateTimeEnabled(cell);
		try {
			weight = cell.getString(JsonKeys.WEIGHT);
		} catch (Exception e) {
			weight = cell.getInt(JsonKeys.WEIGHT) + "";
		}

		subGroupType = cell.has(JsonKeys.TYPE) ? cell.getString(JsonKeys.TYPE) : "";
	}

	private void addReportFooter() {
		AggregationSubtotalBuilder field = calculateAggrField();
		report.subtotalsAtSummary(addAggregationFieldStyle(field));
	}

	private void buildColumnType() {
		if (dataType.equals(DataTypes.NUMBER)) {
			column = col.column(caption, columnName, type.floatType());
		} else if (dateTimeFlag) {
			column = col.column(caption, columnName, type.dateYearToHourType());
		} else if (dataType.equals(DataTypes.DATE)) {
			column = col.column(caption, columnName, type.dateType());
		} else {
			column = col.column(caption, columnName, type.stringType());
		}
	}

	private void setColumndWidth() {
		if (!weight.equals("")) {
			column.setWidth(Integer.parseInt(weight));
		}
	}

	private boolean isDateTimeEnabled(JSONObject cell) {
		boolean result = false;
		try {
			result = cell.getBoolean(JsonKeys.DATE_TIME);
		} catch (JSONException ex) {

		}
		return result;
	}

	private void addAggrField() {
		if (isAggrEnabled()) {
			addSubtotalAtGroupFooter();
			addReportFooter();
		}
	}

	private boolean isAggrEnabled() {
		return column != null && !operationType.equals("") && !operationType.equals("null");
	}

	private void setAlignment() {
		if (horizontalAlignment.equals(Alignments.LEFT)) {
			column.setStyle(Styles.CELL_LEFT);
		} else if (horizontalAlignment.equals(Alignments.RIGHT)) {
			column.setStyle(Styles.CELL_RIGHT);
		} else if (horizontalAlignment.equals(Alignments.JUSTIFIED)) {
			column.setStyle(Styles.CELL_JUSTIFIED);
		} else {
			column.setStyle(Styles.CELL_CENTER);
		}
	}

	private AggregationSubtotalBuilder calculateAggrField() {
		if (operationType.equals(AggregationOperationTypes.SUM)) {
			return DynamicReports.sbt.sum(column);
		} else if (operationType.equals(AggregationOperationTypes.AVG)) {
			return DynamicReports.sbt.avg(column);
		} else if (operationType.equals(AggregationOperationTypes.MAX)) {
			return DynamicReports.sbt.max(column);
		} else if (operationType.equals(AggregationOperationTypes.MIN)) {
			return DynamicReports.sbt.min(column);
		} else {
			return DynamicReports.sbt.count(column);
		}
	}

	private JasperReportBuilder addSubtotalAtGroupFooter() {
		AggregationSubtotalBuilder aggrField = calculateAggrField();
		report.subtotalsAtLastGroupFooter(addAggregationFieldStyle(aggrField));
		return report;
	}

	private AggregationSubtotalBuilder addAggregationFieldStyle(AggregationSubtotalBuilder aggrField) {
		aggrField.setLabel(operationType + ": ");
		aggrField.setLabelStyle(Styles.AGGR_CELL_STYLE);

		if (horizontalAlignment.equals(Alignments.LEFT)) {
			aggrField.setStyle(Styles.FOOTER_LEFT);
		} else if (horizontalAlignment.equals(Alignments.RIGHT)) {
			aggrField.setStyle(Styles.FOOTER_RIGHT);
		} else if (horizontalAlignment.equals(Alignments.JUSTIFIED)) {
			aggrField.setStyle(Styles.FOOTER_JUSTIFIED);
		} else {
			aggrField.setStyle(Styles.FOOTER_CENTER);
		}
		return aggrField;
	}

	private void addCells() {
		for (int index = 0; index < cells.length(); index++) {
			JSONObject cell = cells.getJSONObject(index);
			CustomCell customColumn = new CustomCell.CustomCellBuilder(report).setCell(cell).build();

			if (customColumn.isActive() || isGroupColumns) {
				TextColumnBuilder column = customColumn.getColumn();
				report.addColumn(column);
			}
		}
	}

	public static class CustomCellBuilder {

		private FieldBuilder<String> field;
		private JSONObject cell;
		private JasperReportBuilder report;
		private JSONArray cells;
		private JSONArray groupCells;
		private boolean isGroupColumn;

		public CustomCellBuilder(JasperReportBuilder report) {
			this.report = report;
		}

		public CustomCellBuilder setCell(JSONObject cell) {
			this.cell = cell;
			return this;
		}

		public CustomCellBuilder setField(FieldBuilder<String> field) {
			this.field = field;
			return this;
		}

		public CustomCellBuilder setCells(JSONArray cells) {
			this.cells = cells;
			return this;
		}

		public CustomCellBuilder setGroupColumnFlag(boolean isGroupColumn) {
			this.isGroupColumn = isGroupColumn;
			return this;
		}

		public CustomCellBuilder setGroupCells(JSONArray groupCells) {
			this.groupCells = groupCells;
			return this;
		}

		public CustomCell build() {
			return new CustomCell(this);
		}

	}
}
