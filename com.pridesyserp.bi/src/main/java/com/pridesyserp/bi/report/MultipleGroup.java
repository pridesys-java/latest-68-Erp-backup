package com.pridesyserp.bi.report;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.FieldBuilder;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.group.ColumnGroupBuilder;
import net.sf.dynamicreports.report.builder.group.CustomGroupBuilder;
import net.sf.dynamicreports.report.constant.GroupHeaderLayout;
import net.sf.dynamicreports.report.constant.SplitType;
import org.json.JSONObject;

import com.pridesyserp.bi.constants.JsonKeys;
import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.constants.ReportTypes;
import com.pridesyserp.bi.report.CustomCell.CustomCellBuilder;
import com.pridesyserp.bi.report.CustomField.CustomFieldBuilder;

import java.util.ArrayList;
import java.util.List;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

public class MultipleGroup {
    private JasperReportBuilder report;
    private Property property;

    private MultipleGroup(MultipleGroupBuilder builder) {
        this.report = builder.report;
        this.property = builder.property;
        buildMultipleGroup();
    }

    private void buildMultipleGroup() {
        report.addColumn(col.column(exp.text("")).setWidth(1).setStyle(stl.style().setLeftBorder(stl.pen1Point())));
        List<ColumnGroupBuilder> GROUP_ABOVE = new ArrayList<ColumnGroupBuilder>();
        List<CustomGroupBuilder> GROUP_LEFT = new ArrayList<CustomGroupBuilder>();
        if (property.getGroupList().length() > 0) {
            for (int index = 0; index < property.getGroupList().length(); index++) {
                JSONObject group = property.getGroupList().getJSONObject(index);
                CustomCell customGroup = new CustomCell.CustomCellBuilder(report).setCell(group).build();

                if (customGroup.getSubGroupType().equals(ReportTypes.GROUP_ABOVE)) {
                    TextColumnBuilder groupColumn = customGroup.getColumn();
                    ColumnGroupBuilder grpColumn = grp.group(groupColumn)
                            .setTitleStyle(Styles.BOLD)
                            .setPadding(0)
                            .setTitleWidth(70)
                            .setStyle(Styles.PADDING_LEFT);

                    grpColumn = grpColumn.setHeaderStyle(Styles.GROUP_HEADER)
                            .setHeaderSplitType(SplitType.PREVENT);

                    grpColumn = grpColumn.setHeaderLayout((GroupHeaderLayout.TITLE_AND_VALUE));
                    GROUP_ABOVE.add(grpColumn);
                }
            }
        }

        if (GROUP_ABOVE.size() > 0) {
            ColumnGroupBuilder grpColumn = GROUP_ABOVE.get(GROUP_ABOVE.size() - 1);
            grpColumn = grpColumn.showColumnHeaderAndFooter();

            GROUP_ABOVE.remove(GROUP_ABOVE.size() - 1);
            GROUP_ABOVE.add(grpColumn);
        }
        report.groupBy(GROUP_ABOVE.toArray(new ColumnGroupBuilder[0]));

        if (property.getGroupList().length() > 0) {
            for (int index = 0; index < property.getGroupList().length(); index++) {
                JSONObject group = property.getGroupList().getJSONObject(index);
                CustomCell groupColumn = new CustomCell.CustomCellBuilder(report).setCell(group).build();
                String subGroupType = groupColumn.getSubGroupType();
                String caption = groupColumn.getCaption();

                if (subGroupType.equals(ReportTypes.GROUP_LEFT)) {
                    CustomField customField = new CustomField.CustomFieldBuilder(groupColumn.getColumnName(), groupColumn.getDataType()).setTimeFlag(groupColumn.isDateTimeFlag()).build();
                    FieldBuilder<String> FIELD = customField.getField();
                    TextColumnBuilder column = col.column(caption, FIELD);

                    CustomGroupBuilder GROUP = grp.group(FIELD);
                    GROUP.setHeaderLayout(GroupHeaderLayout.EMPTY).setPadding(0);
                    column.setStyle(Styles.GROUP_LEFT_COLUMN_BORDER);
                    report.addGroup(GROUP);
                    report.setGroupFooterStyle(GROUP, Styles.GROUP_BOTTOM_BORDER);
                    GROUP_LEFT.add(GROUP);
                    column.setPrintWhenExpression(new GroupLeftExpression(GROUP));

                    String weight = group.getString(JsonKeys.WEIGHT);
                    if (!weight.equals("")) {
                        column.setWidth(Integer.parseInt(weight));
                    }
                    report.addColumn(column);
                    report.addColumn(col.column(exp.text("")).setWidth(1).setStyle(stl.style().setLeftBorder(stl.pen1Point())));
                }
            }
        }

        if (GROUP_LEFT.size() > 0) {
            CustomGroupBuilder LAST_GROUP = GROUP_LEFT.get(GROUP_LEFT.size() - 1);
            GROUP_LEFT.remove(GROUP_LEFT.size() - 1);
            GROUP_LEFT.add(LAST_GROUP);
        }
        report.addGroup(GROUP_LEFT.toArray(new CustomGroupBuilder[0]));
        report.setShowColumnTitle(true);
        new CustomCell.CustomCellBuilder(report).setCells(property.getCellList()).build();
    }

    public static class MultipleGroupBuilder {
        private JasperReportBuilder report;
        private Property property;

        MultipleGroupBuilder(JasperReportBuilder report, Property property) {
            this.report = report;
            this.property = property;
        }

        public MultipleGroup build() {
            return new MultipleGroup(this);
        }
    }

}
