package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.pr.jpa.entity.PrSampleDying;
import com.pridesyserp.pr.jpa.entity.PrSampleDyingMachine;
import com.pridesyserp.pr.jpa.entity.PrSampleDyingReceipe;
import com.pridesyserp.pr.jpa.entity.PrSampleDyingTestreport;
import com.pridesyserp.pr.jpa.entity.PrSampledyingProcess;
import com.pridesyserp.pr.jpa.entity.PrSampledyingSpecialFinish;
import com.pridesyserp.pr.jpa.entity.PrWeavingReceipe;
import com.pridesyserp.pr.jpa.repo.PrSampleDyingMachineRepo;
import com.pridesyserp.pr.jpa.repo.PrSampleDyingReceipeRepo;
import com.pridesyserp.pr.jpa.repo.PrSampleDyingRepo;
import com.pridesyserp.pr.jpa.repo.PrSampleDyingTestreportRepo;
import com.pridesyserp.pr.jpa.repo.PrSampledyingProcessRepo;
import com.pridesyserp.pr.jpa.repo.PrSampledyingSpecialFinishRepo;
import com.pridesyserp.pr.jpa.repo.PrWeavingReceipeRepo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PR1056Service {
	private final PrSampleDyingRepo masterRepo;
	private final PrSampleDyingReceipeRepo receipeRepo;
	private final PrSampleDyingMachineRepo machineRepo;
	private final PrSampleDyingTestreportRepo testReportRepo;
	private final ModelService modelService;
	private final CommonService commonService;
	private final PrSampledyingSpecialFinishRepo sampledyingSpecialFinishRepo;
	private final PrSampledyingProcessRepo sampledyingProcessRepo;
	private final SpRepo spRepo;

	@Transactional
	public Map<String, Object> sampleDyeing(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrSampleDying.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrSampleDying master = objectMapper.convertValue(masterData, PrSampleDying.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String,Object> param = new HashMap<>();
			param.put("P_TABLE", "PR_SAMPLEDYING");
			param.put("P_COLUMNN", "SAMPLEDYING_ID");
			param.put("P_DATE", master.DYING_DATE);
			param.put("P_PARENT_NO", null);
			param.put("P_PARENT_COLUMN", null);
			param.put("P_STATIC_PREFIX", null);

			String id = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", param);

			master.SAMPLEDYING_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrSampleDying.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("SAMPLEDYING_ID", master.SAMPLEDYING_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrSampleDying.class, masterData);
		}

		if (request.get("PR_SAMPLEDYING_MACHINE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(machineRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLEDYING_MACHINE"), PrSampleDyingMachine.class);

			request.put("PR_SAMPLEDYING_MACHINE", dtlList);
		}

		if (request.get("PR_SAMPLEDYING_RECEIPE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(receipeRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLEDYING_RECEIPE"), PrSampleDyingReceipe.class);

			request.put("PR_SAMPLEDYING_RECEIPE", dtlList);
		}

		if (request.get("PR_SAMPLEDYING_TESTREPORT") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(testReportRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLEDYING_TESTREPORT"),
					PrSampleDyingTestreport.class);

			request.put("PR_SAMPLEDYING_TESTREPORT", dtlList);
		}

		if (request.get("PR_SAMPLEDYING_SPECIAL_FINISH") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(sampledyingSpecialFinishRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLEDYING_SPECIAL_FINISH"),
					PrSampledyingSpecialFinish.class);

			request.put("PR_SAMPLEDYING_SPECIAL_FINISH", dtlList);
		}

		if (request.get("PR_SAMPLEDYING_PROCESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(sampledyingProcessRepo, master,
					(List<Map<String, Object>>) request.get("PR_SAMPLEDYING_PROCESS"), PrSampledyingProcess.class);

			request.put("PR_SAMPLEDYING_PROCESS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
}
