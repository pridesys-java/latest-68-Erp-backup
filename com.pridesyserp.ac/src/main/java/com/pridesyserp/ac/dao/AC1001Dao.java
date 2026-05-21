/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.ChartCompany;
import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.ChartBA;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.ac.model.CostAllocationSetup;

import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1001Dao extends BaseDao {

    Chart saveChart(Chart bank);

    ChartCostCenter saveChartCostlist(ChartCostCenter ChartCostlists);

    ChartCompany saveChartCompany(ChartCompany chartCompany);

    CostAllocationSetup saveCoaAllocationsSetup(CostAllocationSetup costAlloSetup);

    ChartBA saveChartBA(ChartBA chartBA);

    String chartDelete(String ACC_NO);

    String chartCompanyDelete(String ACC_NO);

    void processApplyAll(Long accNo, Long companyNo, Long userNo);

}
