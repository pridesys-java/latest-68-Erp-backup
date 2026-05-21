package com.pridesyserp.bi.report;

import net.sf.dynamicreports.report.base.expression.AbstractSimpleExpression;
import net.sf.dynamicreports.report.builder.DynamicReports;
import net.sf.dynamicreports.report.builder.group.CustomGroupBuilder;
import net.sf.dynamicreports.report.definition.ReportParameters;

/**
 * Created by khirul
 * on 8/20/2017.
 */
public class GroupLeftExpression extends AbstractSimpleExpression<Boolean> {
    CustomGroupBuilder group;

    public GroupLeftExpression(CustomGroupBuilder group) {
        this.group = group;
    }

    public Boolean evaluate(ReportParameters reportParameters) {
        int groupNumber = DynamicReports.exp.groupRowNumber(group).evaluate(reportParameters);
        return groupNumber == 1;
    }
}
