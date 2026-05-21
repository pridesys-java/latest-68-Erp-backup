package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrBudgetcommissiondtl;
import com.pridesyserp.gr.jpa.repo.GrBudgetcommissiondtlRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudget;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetadjustRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetvalRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrCmCosting;
import com.pridesyserp.gr.jpa.repo.GrCmCostingRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetCost;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetadjust;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetdtl;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetval;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetCostRepo;

@Service
public class GR1201Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrBudgetcommissiondtlRepo grBudgetcommissiondtlRepo;

	@Autowired
	GrOrderbudgetRepo grOrderbudgetRepo;

	@Autowired
	GrOrderbudgetvalRepo grOrderbudgetvalRepo;

	@Autowired
	GrOrderbudgetdtlRepo grOrderbudgetdtlRepo;

	@Autowired
	GrOrderbudgetadjustRepo orderbudgetadjustRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	KeyDao keyDao;

	@Transactional
	public List<GrBudgetcommissiondtl> grBudgetcommissiondtlList(List<GrBudgetcommissiondtl> data) {
		return modelService.saveDtls(grBudgetcommissiondtlRepo, data);
	}

	@Transactional
	public Map<String, Object> grOrderbudgetSingle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOrderbudget.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOrderbudget master = objectMapper.convertValue(masterData, GrOrderbudget.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			String id = keyDao.getNewId("GR_ORDERBUDGET", "ORDERBUDGET_ID", String.valueOf(master.BUDGET_DATE), null,
					null, null);
			master.ORDERBUDGET_ID = id;

			master = modelService.save(grOrderbudgetRepo, master);

			request.put(commonService.getPkName(GrOrderbudget.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("ORDERBUDGET_ID", master.ORDERBUDGET_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOrderbudget.class, masterData);
		}

		if (request.get("GR_ORDERBUDGETVAL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grOrderbudgetvalRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERBUDGETVAL"), GrOrderbudgetval.class);

			request.put("GR_ORDERBUDGETVAL", dtlList);
		}

		if (request.get("GR_ORDERBUDGETDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grOrderbudgetdtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERBUDGETDTL"), GrOrderbudgetdtl.class);

			request.put("GR_ORDERBUDGETDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrderbudgetRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Autowired
	GrCmCostingRepo grCmCostingRepo;

	@Transactional
	public GrCmCosting grCmCostingSingle(GrCmCosting data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grCmCostingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grCmCostingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grCmCostingRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Autowired
	GrOrderbudgetCostRepo grOrderbudgetCostRepo;

	@Transactional
	public List<GrOrderbudgetCost> grOrderbudgetCistList(List<GrOrderbudgetCost> data) {
		return modelService.saveDtls(grOrderbudgetCostRepo, data);
	}

	@Transactional
	public List<GrOrderbudgetCost> grOrderbudgetCostList(List<GrOrderbudgetCost> data) {
		return modelService.saveDtls(grOrderbudgetCostRepo, data);
	}

	public List<Map<String, Object>> grorderbudgetadjustList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(orderbudgetadjustRepo, data,
				GrOrderbudgetadjust.class);
		return response;
	}

	// #API_SECTION#

}
