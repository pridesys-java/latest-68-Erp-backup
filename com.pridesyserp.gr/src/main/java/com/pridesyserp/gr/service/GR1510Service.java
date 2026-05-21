package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import com.pridesyserp.gr.jpa.repo.GrBulletintemplageRepo;
import com.pridesyserp.gr.jpa.repo.GrBulletintemplagedtlRepo;
import lombok.RequiredArgsConstructor;
import com.pridesyserp.gr.jpa.entity.GrBulletintemplate;
import com.pridesyserp.gr.jpa.entity.GrBulletintemplatedtl;

@RequiredArgsConstructor
@Service
public class GR1510Service {

	private final ModelService modelService;
	private final GrBulletintemplageRepo masterRepo;
	private final GrBulletintemplagedtlRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveGrBulletinTemplate(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrBulletintemplate.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrBulletintemplate master = objectMapper.convertValue(masterData, GrBulletintemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrBulletintemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrBulletintemplate.class, masterData);
		}

		if (request.get("GR_BULLETINTEMPLATEDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_BULLETINTEMPLATEDTL"), GrBulletintemplatedtl.class);

			request.put("GR_BULLETINTEMPLATEDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
