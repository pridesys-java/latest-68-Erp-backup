package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.gr.jpa.entity.GrConfig;
import com.pridesyserp.gr.jpa.repo.GrConfigRepo;

@Service
public class GR1125Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrConfigRepo masterRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> grConfigSingle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrConfig.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrConfig master = objectMapper.convertValue(masterData, GrConfig.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrConfig.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrConfig.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
