package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcBackcoating;
import com.pridesyserp.hc.jpa.entity.HcProdTechnique;
import com.pridesyserp.hc.jpa.entity.InItem;
import com.pridesyserp.hc.jpa.entity.InItemConsumption;
import com.pridesyserp.hc.jpa.entity.InItemWiseProcess;
import com.pridesyserp.hc.jpa.entity.InStoreitem;
import com.pridesyserp.hc.jpa.entity.PrSetupProcess;
import com.pridesyserp.hc.jpa.repo.HcBackcoatingRepo;
import com.pridesyserp.hc.jpa.repo.HcInItemConsumptionRepo;
import com.pridesyserp.hc.jpa.repo.HcInItemRepo;
import com.pridesyserp.hc.jpa.repo.HcInItemWiseProcessRepo;
import com.pridesyserp.hc.jpa.repo.HcInStoreitemRepo;
import com.pridesyserp.hc.jpa.repo.HcPrSetupProcessRepo;
import com.pridesyserp.hc.jpa.repo.HcProdTechniqueRepo;

import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1009Service {

	private final ModelService modelService;
	private final HcInItemRepo masterRepo;
	private final HcInItemConsumptionRepo itemConsumptionRepo;
	private final CommonService commonService;
	private final HcInStoreitemRepo storeitemRepo;
	private final HcInItemWiseProcessRepo itemWiseProcessRepo;
	private final HcPrSetupProcessRepo setupProcessRepo;
	private final HcProdTechniqueRepo techniqueRepo;
	private final HcBackcoatingRepo backcoatingRepo;
	

	@Transactional
	public Map<String, Object> saveHcProductSetup(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InItem.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InItem master = objectMapper.convertValue(masterData, InItem.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.ITEM_ID = String.valueOf(master.ITEM_NO);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InItem.class), master.pickNo());
			request.put("ITEM_ID", master.ITEM_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItem.class, masterData);
		}
		if (request.get("IN_ITEM_CONSUMPTION") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemConsumptionRepo, master,
					(List<Map<String, Object>>) request.get("IN_ITEM_CONSUMPTION"), InItemConsumption.class);

			request.put("IN_ITEM_CONSUMPTION", srlDtlList);
		}
		if (request.get("IN_STOREITEM") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(storeitemRepo, master,
					(List<Map<String, Object>>) request.get("IN_STOREITEM"), InStoreitem.class);

			request.put("IN_STOREITEM", srlDtlList);
		}
		if (request.get("IN_ITEM_WISE_PROCESS") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemWiseProcessRepo, master,
					(List<Map<String, Object>>) request.get("IN_ITEM_WISE_PROCESS"), InItemWiseProcess.class);

			request.put("IN_ITEM_WISE_PROCESS", srlDtlList);
		}
		if (request.get("IN_ITEM_WISE_CHEMICAL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemConsumptionRepo, master,
					(List<Map<String, Object>>) request.get("IN_ITEM_WISE_CHEMICAL"), InItemConsumption.class);

			request.put("IN_ITEM_WISE_CHEMICAL", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;

	}

	public List<Map<String, Object>> saveHcSetupProcess(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(setupProcessRepo, data, PrSetupProcess.class);
		return response;
	}

	public List<Map<String, Object>> saveHcProdTechnique(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(techniqueRepo, data, HcProdTechnique.class);
		return response;
	}

	public List<Map<String, Object>> saveHcbackcoating(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(backcoatingRepo, data, HcBackcoating.class);
		return response;
	}

}
