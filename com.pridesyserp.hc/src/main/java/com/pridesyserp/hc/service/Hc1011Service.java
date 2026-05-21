package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcCost;
import com.pridesyserp.hc.jpa.entity.HcCostdtl;
import com.pridesyserp.hc.jpa.entity.HcRawitemCost;
import com.pridesyserp.hc.jpa.repo.HcCostRepo;
import com.pridesyserp.hc.jpa.repo.HcCostdtlRepo;
import com.pridesyserp.hc.jpa.repo.HcRawitemCostRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1011Service {

	private final ModelService modelService;
	private final HcCostRepo masterRepo;
	private final HcCostdtlRepo dtlRepo;
	private final HcRawitemCostRepo rawitemCostRepo;
	private final CommonService commonService;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveHcCost(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcCost.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcCost master = objectMapper.convertValue(masterData, HcCost.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			String id = keyDao.getNewId("HC_COST", "COST_ID", String.valueOf(master.COST_DATE), null, null, null);
			master.COST_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HcCost.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("COST_ID", master.COST_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcCost.class, masterData);
		}
		if (request.get("HC_COSTDTL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("HC_COSTDTL"), HcCostdtl.class);

			request.put("HC_COSTDTL", srlDtlList);
		}

		if (request.get("HC_RAWITEM_COST") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(rawitemCostRepo, master,
					(List<Map<String, Object>>) request.get("HC_RAWITEM_COST"), HcRawitemCost.class);

			request.put("HC_RAWITEM_COST", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;

	}
}
