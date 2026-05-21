package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.pridesyserp.pr.jpa.entity.PrFgformuladtl;
import com.pridesyserp.pr.jpa.entity.PrInItemcost;
import com.pridesyserp.pr.jpa.entity.PrMachine;
import com.pridesyserp.pr.jpa.entity.PrMachinefg;
import com.pridesyserp.pr.jpa.entity.PrOper;
import com.pridesyserp.pr.jpa.entity.PrOperdtl;
import com.pridesyserp.pr.jpa.repo.PrFgformuladtlRepo;
import com.pridesyserp.pr.jpa.repo.PrInItemcostRepo;
import com.pridesyserp.pr.jpa.repo.PrMachineRepo;
import com.pridesyserp.pr.jpa.repo.PrMachinefgRepo;
import com.pridesyserp.pr.jpa.repo.PrOperRepo;
import com.pridesyserp.pr.jpa.repo.PrOperdtlRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1007Service {

	private final ModelService modelService;
	private final PrOperRepo masterRepo;
	private final PrOperdtlRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveOperation(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrOper.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrOper master = objectMapper.convertValue(masterData, PrOper.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrOper.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrOper.class, masterData);
		}

		if (request.get("PR_OPERDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("PR_OPERDTL"), PrOperdtl.class);

			request.put("PR_OPERDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}


	



}
