/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.ac.model.ChartCompany;
import com.pridesyserp.ac.model.CostAllocationSetup;
import java.util.List;


/**
 *
 * @author pridesys
 */
public interface AC1001Service {

    Chart saveChart(Chart chart);

    List<ChartCostCenter> saveChartCostlist(List<ChartCostCenter> chartCostlists);

    List<ChartCompany> saveChartCompany(List<ChartCompany> companyList);

    List<CostAllocationSetup> saveCoaAllocationsSetup(List<CostAllocationSetup> costAllocationList);
    
    List<ChartCompany> saveApplyAll(List<ChartCompany> chartCompanyList);
}
