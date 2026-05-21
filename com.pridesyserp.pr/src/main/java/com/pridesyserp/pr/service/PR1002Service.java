package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pridesyserp.pr.jpa.entity.PrFabAnalysis;
import com.pridesyserp.pr.jpa.entity.PrFabAnalysisConstruct;
import com.pridesyserp.pr.jpa.entity.PrFabAnalysisProcess;
import com.pridesyserp.pr.jpa.entity.PrFabProposedConstruct;
import com.pridesyserp.pr.jpa.repo.PrFabAnalysisConstructRepo;
import com.pridesyserp.pr.jpa.repo.PrFabAnalysisProcessRepo;
import com.pridesyserp.pr.jpa.repo.PrFabAnalysisRepo;
import com.pridesyserp.pr.jpa.repo.PrFabProposedConstructRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1002Service {
	private final PrFabAnalysisRepo masterRepo;
	private final PrFabAnalysisProcessRepo analysisProcessRepo;
	private final PrFabAnalysisConstructRepo analysisConstructRepo;
	private final PrFabProposedConstructRepo proposedConstructRepo;
	private final ModelService modelService;
	private final CommonService commonService;
	private final SpRepo spRepo;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveFabAnalysis(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrFabAnalysis.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrFabAnalysis master = objectMapper.convertValue(masterData, PrFabAnalysis.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			String id = keyDao.getNewId("PR_FAB_ANALYSIS", "ANALYSIS_CODE", String.valueOf(master.DELIVERY_DATE), null,
					null, null);
			master.ANALYSIS_CODE = id;

			request.put(commonService.getPkName(PrFabAnalysis.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("ANALYSIS_CODE", master.ANALYSIS_CODE);
			master = modelService.save(masterRepo, master);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrFabAnalysis.class, masterData);
		}

		if (request.get("PR_FAB_ANALYSIS_PROCESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(analysisProcessRepo, master,
					(List<Map<String, Object>>) request.get("PR_FAB_ANALYSIS_PROCESS"), PrFabAnalysisProcess.class);

			request.put("PR_FAB_ANALYSIS_PROCESS", dtlList);
		}
		if (request.get("PR_FAB_ANALYSIS_CONSTRUCT") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(analysisConstructRepo, master,
					(List<Map<String, Object>>) request.get("PR_FAB_ANALYSIS_CONSTRUCT"), PrFabAnalysisConstruct.class);

			request.put("PR_FAB_ANALYSIS_CONSTRUCT", dtlList);
		}
		if (request.get("PR_FAB_PROPOSED_CONSTRUCT") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(proposedConstructRepo, master,
					(List<Map<String, Object>>) request.get("PR_FAB_PROPOSED_CONSTRUCT"), PrFabProposedConstruct.class);

			request.put("PR_FAB_PROPOSED_CONSTRUCT", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
}
