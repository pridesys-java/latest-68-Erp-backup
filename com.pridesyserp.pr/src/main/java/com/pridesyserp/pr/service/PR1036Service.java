package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import com.pridesyserp.pr.jpa.entity.PrItemProcess;
import com.pridesyserp.pr.jpa.repo.PrItemProcessRepo;
//#IMPORT_SECTION#

@Service
public class PR1036Service {

	@Autowired
	ModelService modelService;

	@Autowired
	PrItemProcessRepo prItemProcessRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> prItemProcess(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrItemProcess.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrItemProcess master = objectMapper.convertValue(masterData, PrItemProcess.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(prItemProcessRepo, master);

			request.put(commonService.getPkName(PrItemProcess.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrItemProcess.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			prItemProcessRepo.deleteById(master.pickNo());
		}
		return request;

	}

}
