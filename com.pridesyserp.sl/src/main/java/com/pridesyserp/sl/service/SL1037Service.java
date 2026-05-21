/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlIndIndent;
import com.pridesyserp.sl.jpa.entity.SlIndIndentdtl;
import com.pridesyserp.sl.jpa.entity.SlIndRequisition;
import com.pridesyserp.sl.jpa.entity.SlIndSuppoffer;
import com.pridesyserp.sl.jpa.entity.SlIndTerm;
import com.pridesyserp.sl.jpa.entity.SlIndTermSetup;
import com.pridesyserp.sl.jpa.entity.SlIndTermTemplate;
import com.pridesyserp.sl.jpa.entity.SlIndTermTemplatedtl;
import com.pridesyserp.sl.jpa.entity.SlPiterm;
import com.pridesyserp.sl.jpa.entity.SlTermsetup;
import com.pridesyserp.sl.jpa.repo.SlIndIndentRepo;
import com.pridesyserp.sl.jpa.repo.SlIndIndentdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitionRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitiondtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndSuppofferRepo;
import com.pridesyserp.sl.jpa.repo.SlIndSuppofferdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndTermRepo;
import com.pridesyserp.sl.jpa.repo.SlIndTermSetupRepo;
import com.pridesyserp.sl.jpa.repo.SlIndTermTemplateRepo;
import com.pridesyserp.sl.jpa.repo.SlIndTermTemplatedtlRepo;
import com.pridesyserp.sl.jpa.repo.SlPitermRepo;
import com.pridesyserp.sl.jpa.repo.SlTermsetupRepo;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Id;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
public class SL1037Service {

	@Autowired
	AuthService auth;

	@Autowired
	SpRepo spRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	SlIndIndentRepo masterRepo;

	@Autowired
	SlIndIndentdtlRepo indIndentdtlRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	SlIndTermRepo indTermRepo;

	@Autowired
	SlIndTermSetupRepo indTermSetupRepo;

	@Autowired
	SlIndTermTemplateRepo indTermTemplateRepo;

	@Autowired
	SlIndTermTemplatedtlRepo indTermTemplatedtlRepo;

	@Transactional
	public Map<String, Object> saveSlIndent(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlIndIndent.class);
		if (request.get("SL_IND_INDENTDTL") != null) {
			masterData.put("SL_IND_INDENTDTL",
					modelService.getDtlList(request, "SL_IND_INDENTDTL", SlIndIndentdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlIndIndent master = objectMapper.convertValue(masterData, SlIndIndent.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfo(master);
			master.IND_NO = masterRepo.getIndentPk();

			if (master.IND_ID == null) {
				Map<String, Object> param = new HashMap<>();
				param.put("P_IND_TYPE", master.IND_TYPE);
				param.put("P_IND_ID", master.IND_ID);
				param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
				param.put("P_IND_DATE", master.IND_DATE);
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("G_USER_NO", auth.getUserNo());
				String indId = spRepo.callFunctionString(null, "FG_SL1037_IND_ID_GEN", param);
				master.IND_ID = indId;
			}

			master = modelService.save(masterRepo, master);

			request.put("IND_NO", master.IND_NO);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndIndent.class, masterData);
		}

		if (master.SL_IND_INDENTDTL != null) {
			List<Map<String, Object>> dtlList = saveIndentDtls(master,
					(List<Map<String, Object>>) request.get("SL_IND_INDENTDTL"), SlIndIndentdtl.class);

			request.put("SL_IND_INDENTDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveIndentDtls(SlIndIndent master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlIndIndentdtl dtl = objectMapper.convertValue(dtlData, SlIndIndentdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.IND_NO = master.IND_NO;
				dtl = modelService.save(indIndentdtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("IND_NO", dtl.IND_NO);

				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				indIndentdtlRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveSlpiTerm(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(indTermRepo, request, SlIndTerm.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveTermSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(indTermSetupRepo, request, SlIndTermSetup.class);
		return response;
	}

	@Transactional
	public Map<String, Object> saveSlIndTermTemplate(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, SlIndTermTemplate.class);
		if (request.get("SL_IND_TERM_TEMPLATEDTL") != null) {
			masterData.put("SL_IND_TERM_TEMPLATEDTL",
					modelService.getDtlList(request, "SL_IND_TERM_TEMPLATEDTL", SlIndTermTemplatedtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlIndTermTemplate master = objectMapper.convertValue(masterData, SlIndTermTemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(indTermTemplateRepo, master);

			request.put(commonService.getPkName(SlIndTermTemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndTermTemplate.class, masterData);
		}

		if (master.SL_IND_TERM_TEMPLATEDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(indTermTemplatedtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_IND_TERM_TEMPLATEDTL"), SlIndTermTemplatedtl.class);

			request.put("SL_IND_TERM_TEMPLATEDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			indTermTemplateRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
