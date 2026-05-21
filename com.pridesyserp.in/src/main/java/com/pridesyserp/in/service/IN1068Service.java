
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InLcCost;
import com.pridesyserp.in.jpa.entity.InLcCostdtl;
import com.pridesyserp.in.jpa.entity.InLcDutyCost;
import com.pridesyserp.in.jpa.entity.InLcInvCost;
import com.pridesyserp.in.jpa.repo.InLcCostRepo;
import com.pridesyserp.in.jpa.repo.InLcCostdtlRepo;
import com.pridesyserp.in.jpa.repo.InLcDutyCostRepo;
import com.pridesyserp.in.jpa.repo.InLcInvCostRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IN1068Service {

	private final AuthService auth;
	private final InLcCostRepo masterRepo;
	private final InLcCostdtlRepo costdtlRepo;
	private final InLcInvCostRepo invCostRepo;
	private final InLcDutyCostRepo dutyCostRepo;
	private final ModelService modelService;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveTrnIsuAndTrnReceive(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InLcCost.class);
		if (request.get("IN_LC_COSTDTL") != null) {
			masterData.put("IN_LC_COSTDTL", modelService.getDtlList(request, "IN_LC_COSTDTL", InLcCostdtl.class));
		}
		if (request.get("IN_LC_INV_COST") != null) {
			masterData.put("IN_LC_INV_COST", modelService.getDtlList(request, "IN_LC_INV_COST", InLcInvCost.class));
		}
		if (request.get("IN_LC_DUTY_COST") != null) {
			masterData.put("IN_LC_DUTY_COST", modelService.getDtlList(request, "IN_LC_DUTY_COST", InLcDutyCost.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InLcCost master = objectMapper.convertValue(masterData, InLcCost.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
			
			request.put(commonService.getPkName(InLcCost.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InLcCost.class, masterData);
		}
		if (master.IN_LC_COSTDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(costdtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_LC_COSTDTL"), InLcCostdtl.class);
			
			request.put("IN_LC_COSTDTL", dtlList);
		}
		if (master.IN_LC_INV_COST != null) {
			List<Map<String, Object>> invList = modelService.saveDtl(invCostRepo, master,
					(List<Map<String, Object>>) request.get("IN_LC_INV_COST"), InLcInvCost.class);
			
			request.put("IN_LC_INV_COST", invList);
		}
		if (master.IN_LC_DUTY_COST != null) {
			List<Map<String, Object>> dutyList = modelService.saveDtl(dutyCostRepo, master,
					(List<Map<String, Object>>) request.get("IN_LC_DUTY_COST"), InLcDutyCost.class);
			
			request.put("IN_LC_DUTY_COST", dutyList);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.LC_COST_NO);
		}

		return request;

	}

}
