/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.util.List;

import com.pridesyserp.ac.jpa.entity.AcChartReflist;

/**
 *
 * @author pridesys
 */
public class Chart extends Model {

    public String ACC_NO;
    public String ACC_CODE;
    public String ACC_NAME;
    public String OLD_ACC_CODE;
    public String DESCR;
    public Long ACTIVE;
    public Long PARENT_ACC_NO;
    public Long NATURE_NO;
    public String NATURE_CODE;
    public String NATURE_NAME;

    public Long ORDER_SL;

    public Long COST_FLG;
    public Long BA_FLG;
    public Long RECURRING_FLAG;

    public String SUMMARY_REPORT_LVL;
    public String PARENT_NAME;
    public String BA_NAME;
    public String BU_NAME;
    public Long CNT;

    public Integer LVL;
    public Long POST_FLG;

    public String BA_SEL_TYPE;
    public Long DEFAULT_CUR_NO;
    public Long ALLOCATION_ACTIVE;
    public Long REF_ACC_NO;
    public Long BU_NO;
    public static String CHART_ACC_NO;
    public Long SQL_STATE;
    public List<ChartCostCenter> chartCostList;
    public List<ChartCompany> companyList;
    public List<ChartBA> chartBaList;
    public List<CostAllocationSetup> costAllocationList;
    public List<AcChartReflist> chartRefList;
    
    public String COST_SEL_TYPE;
    public String MAP_ACC;
    public String COST_NO;
    public String COST_NAME;
    public String ALLOCATION_PER;
    
    public Long REF_FLG;
    public String REF_SEL_TYPE;
    
}
