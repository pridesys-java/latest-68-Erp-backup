package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.PrArticle;
import com.pridesyserp.hc.jpa.entity.PrArticleprocess;
import com.pridesyserp.hc.jpa.entity.PrArticlesize;
import com.pridesyserp.hc.jpa.entity.PrProdprocesstemplate;
import com.pridesyserp.hc.jpa.entity.PrProdprocesstemplatedtl;
import com.pridesyserp.hc.jpa.repo.HcArticleRepo;
import com.pridesyserp.hc.jpa.repo.HcArticleprocessRepo;
import com.pridesyserp.hc.jpa.repo.HcArticlesizeRepo;
import com.pridesyserp.hc.jpa.repo.HcProdprocesstemplateRepo;
import com.pridesyserp.hc.jpa.repo.HcProdprocesstemplatedtlRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1003Service {

	private final ModelService modelService;
	private final HcArticleRepo masterRepo;
	private final HcArticlesizeRepo sizeRepo;
	private final HcArticleprocessRepo processRepo;
	private final HcProdprocesstemplateRepo templateRepo;
	private final HcProdprocesstemplatedtlRepo templatedtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> savePrArticle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrArticle.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrArticle master = objectMapper.convertValue(masterData, PrArticle.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrArticle.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrArticle.class, masterData);
		}

		if (request.get("PR_ARTICLESIZE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(sizeRepo, master,
					(List<Map<String, Object>>) request.get("PR_ARTICLESIZE"), PrArticlesize.class);

			request.put("PR_ARTICLESIZE", dtlList);
		}

		if (request.get("PR_ARTICLEPROCESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(processRepo, master,
					(List<Map<String, Object>>) request.get("PR_ARTICLEPROCESS"), PrArticleprocess.class);

			request.put("PR_ARTICLEPROCESS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;

	}

	@Transactional
	public Map<String, Object> savePrProdprocesstemplate(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrProdprocesstemplate.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrProdprocesstemplate master = objectMapper.convertValue(masterData, PrProdprocesstemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(templateRepo, master);

			request.put(commonService.getPkName(PrProdprocesstemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrProdprocesstemplate.class,
					masterData);
		}

		if (request.get("PR_PRODPROCESSTEMPLATEDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(templatedtlRepo, master,
					(List<Map<String, Object>>) request.get("PR_PRODPROCESSTEMPLATEDTL"),
					PrProdprocesstemplatedtl.class);

			request.put("PR_PRODPROCESSTEMPLATEDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			templateRepo.deleteById(master.pickNo());
		}

		return request;

	}

}
