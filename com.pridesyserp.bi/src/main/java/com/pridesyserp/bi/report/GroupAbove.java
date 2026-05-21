package com.pridesyserp.bi.report;


import lombok.Getter;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.group.ColumnGroupBuilder;
import net.sf.dynamicreports.report.constant.GroupHeaderLayout;
import net.sf.dynamicreports.report.constant.SplitType;
import org.json.JSONObject;

import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.report.CustomCell.CustomCellBuilder;

import static net.sf.dynamicreports.report.builder.DynamicReports.grp;

public class GroupAbove {
    @Getter
    private JasperReportBuilder report;
    private Property property;

    private GroupAbove(GroupAboveBuilder builder) {
        this.report = builder.report;
        this.property = builder.property;
        buildGroup();
    }

    private void buildGroup() {
        new CustomCell.CustomCellBuilder(report).setCells(property.getCellList()).build();
        ColumnGroupBuilder[] groups = null;
        if (property.getGroupList().length() > 0) {
            groups = new ColumnGroupBuilder[property.getGroupList().length()];
            for (int index = 0; index < property.getGroupList().length(); index++) {
                JSONObject group = property.getGroupList().getJSONObject(index);
                TextColumnBuilder groupColumn = new CustomCell.CustomCellBuilder(report).setCell(group).build().getColumn();

                ColumnGroupBuilder GROUP = grp.group(groupColumn)
                        .setTitleStyle(Styles.BOLD)
                        .setPadding(0)
                        .setTitleWidth(70)
                        .setStyle(Styles.PADDING_LEFT);

                GROUP = GROUP.setHeaderLayout((GroupHeaderLayout.TITLE_AND_VALUE))
                        .setHeaderStyle(Styles.GROUP_HEADER)
                        .setHeaderSplitType(SplitType.PREVENT);
                groups[index] = GROUP;
            }
        }

        addGroupHeaderFooter(groups);
        report.groupBy(groups);
    }

    private ColumnGroupBuilder[] addGroupHeaderFooter(ColumnGroupBuilder[] groups) {
        groups[property.getGroupList().length() - 1] = groups[property.getGroupList().length() - 1];
        groups[property.getGroupList().length() - 1] = groups[property.getGroupList().length() - 1].showColumnHeaderAndFooter();
        return groups;
    }

    public static class GroupAboveBuilder {
        private JasperReportBuilder report;
        private Property property;

        GroupAboveBuilder(JasperReportBuilder report, Property property) {
            this.report = report;
            this.property = property;
        }

        public GroupAbove build() {
            return new GroupAbove(this);
        }
    }
}
