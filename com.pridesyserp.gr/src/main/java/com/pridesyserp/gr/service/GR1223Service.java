package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrProjection;
import com.pridesyserp.gr.jpa.entity.GrProjectiondtl;
import com.pridesyserp.gr.jpa.repo.GrProjectionRepo;
import com.pridesyserp.gr.jpa.repo.GrProjectiondtlRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1223Service {

	private final ModelService modelService;
	private final GrProjectionRepo masterRepo;
	private final GrProjectiondtlRepo dtlRepo;
	private final CommonService commonService;
	private final SpRepo spRepo;

	@Transactional
	public Map<String, Object> grProjectionSingle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrProjection.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrProjection master = objectMapper.convertValue(masterData, GrProjection.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			Map<String, Object> param = new HashMap<>();
			master.PROJECTION_ID = spRepo.callFunctionString("FG_GR1223_PROJECTION_ID", param);
			
			master = modelService.save(masterRepo, master);
			

			request.put(commonService.getPkName(GrProjection.class), master.pickNo());
			request.put("PROJECTION_ID", master.PROJECTION_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrProjection.class, masterData);
		}

		if (request.get("GR_PROJECTIONDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_PROJECTIONDTL"), GrProjectiondtl.class);

			request.put("GR_PROJECTIONDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
