/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1806Dao;
import com.pridesyserp.gr.jpa.entity.GrImport;
import com.pridesyserp.gr.jpa.entity.GrImportactivitiy;
import com.pridesyserp.gr.jpa.entity.GrImportaddicol;
import com.pridesyserp.gr.jpa.entity.GrImportaddicolhead;
import com.pridesyserp.gr.jpa.entity.GrImportdoc;
import com.pridesyserp.gr.jpa.entity.GrImportpi;
import com.pridesyserp.gr.jpa.entity.GrPiDiscount;
import com.pridesyserp.gr.jpa.repo.GrImportRepo;
import com.pridesyserp.gr.jpa.repo.GrImportactivitiyRepo;
import com.pridesyserp.gr.jpa.repo.GrImportaddicolRepo;
import com.pridesyserp.gr.jpa.repo.GrImportaddicolheadRepo;
import com.pridesyserp.gr.jpa.repo.GrImportdocRepo;
import com.pridesyserp.gr.jpa.repo.GrImportpiRepo;
import com.pridesyserp.gr.jpa.repo.GrPiDiscountRepo;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class GR1806Service {

	private final ModelService modelService;
	private final GrImportRepo masterRepo;
	private final GrImportactivitiyRepo importactivitiyRepo;
	private final GrImportdocRepo importdocRepo;
	private final GrImportaddicolRepo importaddicolRepo;
	private final GrImportaddicolheadRepo importaddicolheadRepo;
	private final GrPiDiscountRepo discountRepo;
	private final GrImportpiRepo importpiRepo;
	private final CommonService commonService;
	private final GR1806Dao dao;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrImport.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrImport master = objectMapper.convertValue(masterData, GrImport.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			modelService.save(masterRepo, master);

			dao.procCurrentStatus(master);

			request.put(commonService.getPkName(GrImport.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.procCurrentStatus(master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrImport.class, masterData);
		}

		if (request.get("DTL_LIST_Importactivitiy") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(importactivitiyRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_Importactivitiy"), GrImportactivitiy.class);

			request.put("DTL_LIST_Importactivitiy", list);
		}
		if (request.get("DTL_LIST_Importaddicol") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(importaddicolRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_Importaddicol"), GrImportaddicol.class);

			request.put("DTL_LIST_Importaddicol", list);
		}

		if (request.get("DTL_LIST_IMPORTPI") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(importpiRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_IMPORTPI"), GrImportpi.class);

			request.put("DTL_LIST_IMPORTPI", list);
		}

		if (request.get("DTL_LIST_DISCOUNT") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(discountRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_DISCOUNT"), GrPiDiscount.class);

			request.put("DTL_LIST_DISCOUNT", list);
		}

		if (request.get("DTL_LIST_Importdoc") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(importdocRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_Importdoc"), GrImportdoc.class);

			request.put("DTL_LIST_Importdoc", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveDiscount(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(discountRepo, masterList, GrPiDiscount.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveImportaddicolhead(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(importaddicolheadRepo, masterList,
				GrImportaddicolhead.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveImportaddicol(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(importaddicolRepo, masterList, GrImportaddicol.class);
		return response;
	}

	@Transactional
	public boolean delete(Long importNo) {
		importactivitiyRepo.delete(importNo);
		importdocRepo.delete(importNo);
		importaddicolRepo.delete(importNo);
		importpiRepo.delete(importNo);
		masterRepo.delete(importNo);
		return true;
	}

	@Transactional
	public Map savePostVoucher(GrImport master) {

		Map result = dao.savePostVoucher(master);
		return result;

	}
}
