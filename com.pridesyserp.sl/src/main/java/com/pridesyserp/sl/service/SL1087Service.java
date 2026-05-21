package com.pridesyserp.sl.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlPayMode;
import com.pridesyserp.sl.jpa.entity.SlPayModeDtl;
import com.pridesyserp.sl.jpa.repo.SlPayModeDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlPayModeRepo;

@Service
public class SL1087Service {

	@Autowired
	ModelService modelService;

	@Autowired
	SlPayModeRepo masterRepo;

	@Autowired
	SlPayModeDtlRepo dtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> savePayMode(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlPayMode.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlPayModeDtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlPayMode master = objectMapper.convertValue(masterData, SlPayMode.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlPayMode.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlPayMode.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlPayModeDtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}
}
