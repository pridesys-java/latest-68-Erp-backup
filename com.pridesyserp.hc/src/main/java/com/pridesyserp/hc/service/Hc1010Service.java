package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcCosthead;
import com.pridesyserp.hc.jpa.entity.HcCostrate;
import com.pridesyserp.hc.jpa.entity.HcCostratedtl;
import com.pridesyserp.hc.jpa.repo.HcCostheadRepo;
import com.pridesyserp.hc.jpa.repo.HcCostrateRepo;
import com.pridesyserp.hc.jpa.repo.HcCostratedtlRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1010Service {

	private final ModelService modelService;
	private final HcCostheadRepo masterRepo;
	private final HcCostrateRepo dtlRepo;
	private final HcCostratedtlRepo costratedtlRepo;
	private final CommonService commonService;

	public List<HcCosthead> saveHcCostheadData() {
		List<HcCosthead> costheadListData = masterRepo.findAll();
		return costheadListData;
	}

	@Transactional
	public Map<String, Object> saveHcCostrate(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcCostrate.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcCostrate master = objectMapper.convertValue(masterData, HcCostrate.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcCostrate.class, masterData);
		}

		if (request.get("HC_COSTRATEDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(costratedtlRepo, master,
					(List<Map<String, Object>>) request.get("HC_COSTRATEDTL"), HcCostratedtl.class);

			request.put("HC_COSTRATEDTL", dtlList);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveHcCostheadCostrateList(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, HcCosthead.class);
			HcCosthead dtl = objectMapper.convertValue(dtlData, HcCosthead.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(masterRepo, dtl);

				data.put(commonService.getPkName(HcCosthead.class), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), HcCosthead.class, dtlData);
			}

			if (data.get("HC_COSTRATE") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(dtlRepo, dtl,
						(List<Map<String, Object>>) data.get("HC_COSTRATE"), HcCostrate.class);

				data.put("HC_COSTRATE", list);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

}
