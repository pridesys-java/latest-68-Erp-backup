package com.pridesyserp.bi.report;


import lombok.Getter;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.group.CustomGroupBuilder;
import net.sf.dynamicreports.report.constant.GroupHeaderLayout;
import org.json.JSONObject;

import com.pridesyserp.bi.constants.Alignments;
import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.report.CustomCell.CustomCellBuilder;
import com.pridesyserp.bi.report.CustomField.CustomFieldBuilder;

import java.util.ArrayList;
import java.util.List;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

public class GroupLeft {
    @Getter
    private JasperReportBuilder report;
    private Property property;

    private GroupLeft(GroupLeftBuilder builder) {
        report = builder.report;
        property = builder.property;
        buildGroupLeft();
    }

    private void buildGroupLeft() {
        if (property.getGroupList().length() > 0) {
            report.addColumn(col.column(exp.text("")).setWidth(1).setStyle(stl.style().setLeftBorder(stl.pen1Point())));

            List<CustomGroupBuilder> GROUPS = new ArrayList<CustomGroupBuilder>();
            for (int index = 0; index < property.getGroupList().length(); index++) {
                JSONObject cell = property.getGroupList().getJSONObject(index);
                CustomCell customColumn = new CustomCell.CustomCellBuilder(report).setCell(cell).build();

                CustomField customField = new CustomField.CustomFieldBuilder(customColumn.getColumnName(), customColumn.getDataType()).setTimeFlag(customColumn.isDateTimeFlag()).build();
                CustomCell groupColumn = new CustomCell.CustomCellBuilder(report).setCell(cell).setField(customField.getField()).build();
                TextColumnBuilder column = groupColumn.getColumn();
                CustomGroupBuilder GROUP = grp.group(customField.getField());
                GROUP.setHeaderLayout(GroupHeaderLayout.EMPTY).setPadding(0);
                GROUPS.add(GROUP);
                column.setPrintWhenExpression(new GroupLeftExpression(GROUP));
                column = setAlignment(groupColumn.getHorizontalAlignment(), column);

                report.addColumn(column);
                if (property.getGroupList().length() != index + 1) {
                    report.addColumn(col.column(exp.text("")).setWidth(1).setStyle(stl.style().setLeftBorder(stl.pen1Point())));
                }
            }

            report.groupBy(GROUPS.toArray(new CustomGroupBuilder[0]));
        }

        new CustomCell.CustomCellBuilder(report).setCells(property.getCellList()).build();
    }

    private TextColumnBuilder setAlignment(String horizontalAlignment, TextColumnBuilder groupColumn) {
		if (horizontalAlignment.equals(Alignments.LEFT)) {
            groupColumn.setStyle(Styles.GROUP_LEFT_LEFT_ALIGNMENT);
        } else if (horizontalAlignment.equals(Alignments.RIGHT)) {
            groupColumn.setStyle(Styles.GROUP_LEFT_RIGHT_ALIGNMENT);
        } else if (horizontalAlignment.equals(Alignments.JUSTIFIED)) {
            groupColumn.setStyle(Styles.GROUP_LEFT_JUSTIFIED_ALIGNMENT);
        } else {
            groupColumn.setStyle(Styles.GROUP_LEFT_CENTER_ALIGNMENT);
        }

        return groupColumn;
    }

    public static class GroupLeftBuilder {
        private JasperReportBuilder report;
        private Property property;

        GroupLeftBuilder(JasperReportBuilder report, Property property) {
            this.report = report;
            this.property = property;
        }

        public GroupLeft build() {
            return new GroupLeft(this);
        }
    }
}

