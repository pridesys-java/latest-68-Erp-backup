package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.gr.jpa.entity.GrOurRef;
import com.pridesyserp.gr.jpa.repo.GrOurRefRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1126Service {

	private final ModelService modelService;
	private final GrOurRefRepo masterRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveGrOurRef(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOurRef.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOurRef master = objectMapper.convertValue(masterData, GrOurRef.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrOurRef.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOurRef.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
