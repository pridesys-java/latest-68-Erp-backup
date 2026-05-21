/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlIndSuppoffer;
import com.pridesyserp.sl.jpa.entity.SlIndSuppofferdtl;
import com.pridesyserp.sl.jpa.repo.SlIndSuppofferRepo;
import com.pridesyserp.sl.jpa.repo.SlIndSuppofferdtlRepo;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
@RequiredArgsConstructor
public class SL1036Service {

	private final ModelService modelService;
	private final SlIndSuppofferRepo masterRepo;
	private final SlIndSuppofferdtlRepo indSuppofferdtlRepo;
	private final CommonService commonService;
	private final AuthService auth;
	private final SpRepo spRepo;

	@Transactional
	public Map<String, Object> saveSlIndSuppoffer(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlIndSuppoffer.class);
		if (request.get("SL_IND_SUPPOFFERDTL") != null) {
			masterData.put("SL_IND_SUPPOFFERDTL",
					modelService.getDtlList(request, "SL_IND_SUPPOFFERDTL", SlIndSuppofferdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlIndSuppoffer master = objectMapper.convertValue(masterData, SlIndSuppoffer.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_INDOFFER_DATE", master.INDOFFER_DATE);
			param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());

			String id = spRepo.callFunctionString("FG_SL1036_INDOFFER_ID", param);
			master.INDOFFER_ID=id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlIndSuppoffer.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndSuppoffer.class, masterData);
		}

		if (master.SL_IND_SUPPOFFERDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(indSuppofferdtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_IND_SUPPOFFERDTL"), SlIndSuppofferdtl.class);

			request.put("SL_IND_SUPPOFFERDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}

}
