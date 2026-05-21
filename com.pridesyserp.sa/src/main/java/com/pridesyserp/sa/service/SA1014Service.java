
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaGrObjectNotes;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pridesyserp.sa.jpa.repo.SaGrObjectNotesRepo;

@Service
public class SA1014Service {

	@Autowired
	ModelService modelService;

	@Autowired
	SaGrObjectNotesRepo masterRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveUserComments(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaGrObjectNotes.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaGrObjectNotes master = objectMapper.convertValue(masterData, SaGrObjectNotes.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaGrObjectNotes.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaGrObjectNotes.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

}
