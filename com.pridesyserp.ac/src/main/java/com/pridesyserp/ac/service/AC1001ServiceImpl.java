/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1001Dao;
import com.pridesyserp.ac.jpa.entity.AcChartReflist;
import com.pridesyserp.ac.jpa.repo.AcChartReflistRepo;
import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.ac.model.ChartCompany;
import com.pridesyserp.ac.model.ChartBA;
import com.pridesyserp.ac.model.CostAllocationSetup;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
@RequiredArgsConstructor
public class AC1001ServiceImpl implements AC1001Service {

	private final AuthService authService;
	private final AC1001Dao dao;
	private final AcChartReflistRepo chartReflistRepo;
	private final ModelService modelService;

	@Override
	@Transactional
	public Chart saveChart(Chart chart) {
		chart.SS_CREATOR = authService.getUserNo();
		chart.SS_OG_NO = authService.getCompanyNo();
		chart.SS_MODIFIER = authService.getUserNo();
		chart.COMPANY_NO = authService.getCompanyNo();
		// chart.SS_CREATED_ON = DateUtils(Sysdate);
		// chart = dao.saveChart(chart);

		if (chart.SQL_STATE != KEY.SQL_DELETE) {

			chart = dao.saveChart(chart);
		}

		if (chart.chartCostList != null) {
			chart.chartCostList = this.saveChartCostlist(chart.chartCostList);
		}

		if (chart.companyList != null) {
			chart.companyList = this.saveChartCompany(chart.companyList);
		}
		if (chart.chartBaList != null) {
			chart.chartBaList = this.saveChartBA(chart.chartBaList);
		}

		if (chart.costAllocationList != null) {
			chart.costAllocationList = this.saveCoaAllocationsSetup(chart.costAllocationList);
		}
		if (chart.chartRefList != null) {
			for (AcChartReflist cr : chart.chartRefList) {

				if (cr.SQL_STATE == KEY.SQL_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(cr);
				}

				chartReflistRepo.save(cr);
			}
		}

		return chart;
	}

	// @Transactional
	@Override
	public List<ChartCostCenter> saveChartCostlist(List<ChartCostCenter> ChartCostlists) {
		List<ChartCostCenter> resultChartCost = new ArrayList<>();
		for (ChartCostCenter costType : ChartCostlists) {
			costType.SS_CREATOR = authService.getUserNo();
			costType.SS_OG_NO = authService.getCompanyNo();
			costType.COMPANY_NO = authService.getCompanyNo();
			costType.SS_MODIFIER = authService.getUserNo();

			costType.ACC_NO = Chart.CHART_ACC_NO;
			// resultChartCost.add(dao.saveChartCostlist(costType));

			ChartCostCenter chartcost = dao.saveChartCostlist(costType);
			if (chartcost.SQL_STATE != KEY.SQL_DELETE) {
				// resultChartCost.add(dao.saveChartCostlist(chartcost));
				resultChartCost.add(chartcost);
			}
		}
		return resultChartCost;
	}

	// @Transactional
	@Override
	public List<ChartCompany> saveChartCompany(List<ChartCompany> companyList) {

		List<ChartCompany> resultChartCompany = new ArrayList<>();

		for (ChartCompany comlist : companyList) {
			comlist.SS_CREATOR = authService.getUserNo();
			comlist.SS_OG_NO = authService.getCompanyNo();
			// comlist.COMPANY_NO = authService.getCompanyNo();
			comlist.SS_MODIFIER = authService.getUserNo();
			comlist.ACC_NO = Chart.CHART_ACC_NO;
			// dao.saveChartCompany(comlist);
			// resultChartCompany.add(dao.saveChartCompany(comlist));

			ChartCompany chartcom = dao.saveChartCompany(comlist);
			if (chartcom.SQL_STATE != KEY.SQL_DELETE) {
				// resultChartCompany.add(dao.saveChartCompany(chartcom));
				resultChartCompany.add(chartcom);
			}

		}
		return resultChartCompany;
	}
	// @Override
	/// @Transactional

	public List<ChartBA> saveChartBA(List<ChartBA> baList) {

		List<ChartBA> resultChartBA = new ArrayList<>();

		for (ChartBA balist : baList) {
			balist.SS_CREATOR = authService.getUserNo();
			balist.SS_OG_NO = authService.getCompanyNo();
			balist.COMPANY_NO = authService.getCompanyNo();
			balist.SS_MODIFIER = authService.getUserNo();
			balist.ACC_NO = Chart.CHART_ACC_NO;
			// dao.saveChartCompany(comlist);
			// resultChartBA.add(dao.saveChartBA(balist));
			ChartBA chartba = dao.saveChartBA(balist);
			if (chartba.SQL_STATE != KEY.SQL_DELETE) {

				resultChartBA.add(chartba);
			}

		}
		return resultChartBA;
	}

	@Override
	// @Transactional
	public List<CostAllocationSetup> saveCoaAllocationsSetup(List<CostAllocationSetup> costAllocationList) {

		List<CostAllocationSetup> resultCostAllocation = new ArrayList<>();

		for (CostAllocationSetup costAllocationsList : costAllocationList) {
			costAllocationsList.SS_CREATOR = authService.getUserNo();
			costAllocationsList.SS_OG_NO = authService.getCompanyNo();
			costAllocationsList.COMPANY_NO = authService.getCompanyNo();
			costAllocationsList.SS_MODIFIER = authService.getUserNo();
			costAllocationsList.ACC_NO = Chart.CHART_ACC_NO;
			// dao.saveChartCompany(comlist);
			resultCostAllocation.add(dao.saveCoaAllocationsSetup(costAllocationsList));
		}
		return resultCostAllocation;
	}

	@Override
	@Transactional
	public List<ChartCompany> saveApplyAll(List<ChartCompany> chartCompanyList) {
//                               FG_AC1001_COA (P_QUERYOPTIONS 1 & 2     NUMBER,
//                                              P_ACC_NO           NUMBER,
//                                              P_PARENT_ACC_NO    NUMBER,

		for (ChartCompany chartCompany : chartCompanyList) {
			chartCompany.SS_CREATOR = authService.getUserNo();
			chartCompany.SS_OG_NO = authService.getCompanyNo();
			chartCompany.COMPANY_NO = authService.getCompanyNo();
			chartCompany.SS_MODIFIER = authService.getUserNo();

			dao.chartCompanyDelete(chartCompany.ACC_NO);

			dao.saveChartCompany(chartCompany);
		}
		return chartCompanyList;
	}

}
