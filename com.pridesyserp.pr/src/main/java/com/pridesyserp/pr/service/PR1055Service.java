package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.pr.jpa.entity.PrGraysampleProd;
import com.pridesyserp.pr.jpa.entity.PrGraysampleProdDtl;
import com.pridesyserp.pr.jpa.entity.PrGraysampleYarnDtl;
import com.pridesyserp.pr.jpa.entity.PrWeavingReceipe;
import com.pridesyserp.pr.jpa.repo.PrGraysampleProdDtlRepo;
import com.pridesyserp.pr.jpa.repo.PrGraysampleProdRepo;

import com.pridesyserp.pr.jpa.repo.PrGraysampleYarnDtlRepo;
import com.pridesyserp.pr.jpa.repo.PrWeavingReceipeRepo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PR1055Service {
	private final PrGraysampleProdRepo masterRepo;
	private final PrGraysampleProdDtlRepo dtlRepo;
	private final PrGraysampleYarnDtlRepo yarnDtlRepo;
	private final PrWeavingReceipeRepo weavingReceipeRepo;
	private final ModelService modelService;
	private final CommonService commonService;
	private final SpRepo spRepo;

	@Transactional
	public Map<String, Object> saveGreySampleProduction(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrGraysampleProd.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrGraysampleProd master = objectMapper.convertValue(masterData, PrGraysampleProd.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String,Object> param = new HashMap<>();
			param.put("P_TABLE", "PR_GRAYSAMPLE_PROD");
			param.put("P_COLUMNN", "GRAYSAMPLE_PROD_ID");
			param.put("P_DATE", master.RECEIVED_DATE);
			param.put("P_PARENT_NO", null);
			param.put("P_PARENT_COLUMN", null);
			param.put("P_STATIC_PREFIX", null);

			String id = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", param);

			master.GRAYSAMPLE_PROD_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrGraysampleProd.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("GRAYSAMPLE_PROD_ID", master.GRAYSAMPLE_PROD_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrGraysampleProd.class, masterData);
		}

		if (request.get("PR_GRAYSAMPLE_PROD_DTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("PR_GRAYSAMPLE_PROD_DTL"), PrGraysampleProdDtl.class);

			request.put("PR_GRAYSAMPLE_PROD_DTL", dtlList);
		}

		if (request.get("PR_GRAYSAMPLE_YARN_DTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(yarnDtlRepo, master,
					(List<Map<String, Object>>) request.get("PR_GRAYSAMPLE_YARN_DTL"), PrGraysampleYarnDtl.class);

			request.put("PR_GRAYSAMPLE_YARN_DTL", dtlList);
		}
		
		if (request.get("PR_WEAVING_RECEIPE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(weavingReceipeRepo, master,
					(List<Map<String, Object>>) request.get("PR_WEAVING_RECEIPE"), PrWeavingReceipe.class);

			request.put("PR_WEAVING_RECEIPE", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
}
