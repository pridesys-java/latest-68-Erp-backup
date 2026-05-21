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
import com.pridesyserp.pr.jpa.entity.PrSubContractIsu;
import com.pridesyserp.pr.jpa.entity.PrSubContractdtlIsu;
import com.pridesyserp.pr.jpa.repo.PrItemProcessRepo;
import com.pridesyserp.pr.jpa.repo.PrSubContractIsuRepo;
import com.pridesyserp.pr.jpa.repo.PrSubContractdtlIsuRepo;

@Service
public class PR1315Service {

	@Autowired
	ModelService modelService;

	@Autowired
	PrSubContractIsuRepo masterRepo;

	@Autowired
	PrSubContractdtlIsuRepo dtlRepo;

	@Autowired
	CommonService commonService;

	@Transactional
	public Map<String, Object> prSubcontractIssue(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrSubContractIsu.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrSubContractIsu master = objectMapper.convertValue(masterData, PrSubContractIsu.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrSubContractIsu.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrSubContractIsu.class, masterData);
		}

		if (request.get("PR_SUB_CONTRACTDTL_ISU") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo,
					(List<Map<String, Object>>) request.get("PR_SUB_CONTRACTDTL_ISU"), PrSubContractdtlIsu.class);

			request.put("PR_SUB_CONTRACTDTL_ISU", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
}
