package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrOrderfab;
import com.pridesyserp.gr.jpa.repo.GrOrderfabRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderfabdtl;
import com.pridesyserp.gr.jpa.repo.GrOrderfabdtlRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1304Service {

	private final ModelService modelService;
	private final GrOrderfabRepo grOrderfabRepo;
	private final GrOrderfabdtlRepo grOrderfabdtlRepo;
	private final CommonService commonService;

	@Transactional
	public List<GrOrderfab> grOrderfab(List<GrOrderfab> data) {
		return modelService.saveDtls(grOrderfabRepo, data);
	}

	@Transactional
	public List<GrOrderfabdtl> grOrderfabdtlList(List<GrOrderfabdtl> data) {
		return modelService.saveDtls(grOrderfabdtlRepo, data);
	}

	@Transactional
	public Map<String, Object> saveGrOrderfab(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOrderfab.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOrderfab master = objectMapper.convertValue(masterData, GrOrderfab.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOrderfab.class, masterData);
		}

		if (request.get("GR_ORDERFABDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grOrderfabdtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERFABDTL"), GrOrderfabdtl.class);

			request.put("GR_ORDERFABDTL", dtlList);
		}

		return request;
	}
}
