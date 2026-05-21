package com.pridesyserp.pr.service;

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
import com.pridesyserp.pr.jpa.entity.PrSampleReq;
import com.pridesyserp.pr.jpa.entity.PrSampleReqProcess;
import com.pridesyserp.pr.jpa.entity.PrSampleReqdtl;
import com.pridesyserp.pr.jpa.repo.PrSampleReqProcessRepo;
import com.pridesyserp.pr.jpa.repo.PrSampleReqRepo;
import com.pridesyserp.pr.jpa.repo.PrSampleReqdtlRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1054Service {
	private final PrSampleReqRepo masterRepo;
	private final PrSampleReqdtlRepo dtlRepo;
	private final ModelService modelService;
	private final CommonService commonService;
	private final PrSampleReqProcessRepo sampleReqProcessRepo;
	private final SpRepo spRepo;

	@Transactional
	public Map<String, Object> saveSampleReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrSampleReq.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrSampleReq master = objectMapper.convertValue(masterData, PrSampleReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String,Object> param = new HashMap<>();
			param.put("P_TABLE", "PR_SAMPLE_REQ");
			param.put("P_COLUMNN", "SAMPLE_REQ_ID");
			param.put("P_DATE", master.SAMPLE_REQUIRED_DATE);
			param.put("P_PARENT_NO", null);
			param.put("P_PARENT_COLUMN", null);
			param.put("P_STATIC_PREFIX", null);

			String id = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", param);

			master.SAMPLE_REQ_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrSampleReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("SAMPLE_REQ_ID", master.SAMPLE_REQ_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrSampleReq.class, masterData);
		}

		if (request.get("PR_SAMPLE_REQDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLE_REQDTL"), PrSampleReqdtl.class);

			request.put("PR_SAMPLE_REQDTL", dtlList);
		}
		if (request.get("PR_SAMPLE_REQ_PROCESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(sampleReqProcessRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLE_REQ_PROCESS"), PrSampleReqProcess.class);

			request.put("PR_SAMPLE_REQ_PROCESS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
}
