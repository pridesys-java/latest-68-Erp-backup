package com.pridesyserp.bi.report;

import lombok.Getter;
import net.sf.dynamicreports.report.builder.FieldBuilder;
import net.sf.dynamicreports.report.builder.datatype.DataTypes;

import static net.sf.dynamicreports.report.builder.DynamicReports.field;
import static net.sf.dynamicreports.report.builder.DynamicReports.type;

/**
 * Created by khirul on 8/13/2017.
 */
@Getter
public class CustomField {
	private String name;
	private String fieldType;
	private boolean timeFlag;

	private net.sf.dynamicreports.report.builder.FieldBuilder field;

	private CustomField(CustomFieldBuilder builder) {
		this.name = builder.name;
		this.fieldType = builder.fieldType;
		this.timeFlag = builder.timeFlag;
	}

	public FieldBuilder getField() {
		buildField();
		return this.field;
	}

	private void buildField() {
		if (fieldType.equals("NUMBER")) {
			this.field = field(name, type.floatType());
		} else if (fieldType.equals("DATE")) {
			field = field(name, type.dateYearType());
		} else if (timeFlag) {
			field = field(name, type.dateYearToHourType());
		} else {
			field = field(name, type.stringType());
		}
	}

	public static class CustomFieldBuilder {
		private String name;
		private String fieldType;
		private boolean timeFlag;

		public CustomFieldBuilder(String name, String fieldType) {
			this.name = name;
			this.fieldType = fieldType;
		}

		public CustomFieldBuilder setTimeFlag(boolean timeFlag) {
			this.timeFlag = timeFlag;
			return this;
		}

		public CustomField build() {
			return new CustomField(this);
		}

	}

}
