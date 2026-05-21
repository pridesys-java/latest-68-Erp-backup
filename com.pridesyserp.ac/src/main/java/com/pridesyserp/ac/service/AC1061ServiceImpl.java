/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.AcBudgetAdjust;
import com.pridesyserp.ac.jpa.entity.AcBudgetAdjustMst;
import com.pridesyserp.ac.jpa.repo.AcBudgetAdjustMstRepo;
import com.pridesyserp.ac.jpa.repo.AcBudgetAdjustRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

/**
 * @author Md. Meher dewan
 */

@RequiredArgsConstructor
@Service
public class AC1061ServiceImpl implements AC1061Service {

	private final ModelService modelService;
	private final AcBudgetAdjustMstRepo masterRepo;
	private final AcBudgetAdjustRepo dtlRepo;
	private final CommonService commonService;

//	@Override
//	public AcBudgetAdjustMst saveAcBudgetAdjustMst(AcBudgetAdjustMst data) {
//
//		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
//
//			modelService.bindAccessInfoWithNoWhenInsert(data);
//
//			data = modelService.save(masterRepo, data);
//
//		} else if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
//
//			data = modelService.save(masterRepo, data);
//
//		} else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
//
//			masterRepo.delete(data);
//
//		}
//
//		if (data.AcBudgetAdjust != null) {
//			data.AcBudgetAdjust = modelService.saveDtls(dtlRepo, data, data.AcBudgetAdjust);
//		}
//
//		return data;
//
//	}
	
	@Transactional
	public Map<String, Object> saveAcBudgetAdjustMst(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, AcBudgetAdjustMst.class);
		ObjectMapper objectMapper = new ObjectMapper();
		AcBudgetAdjustMst master = objectMapper.convertValue(masterData, AcBudgetAdjustMst.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(AcBudgetAdjustMst.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcBudgetAdjustMst.class, masterData);
		}

		if (request.get("AcBudgetAdjust") != null) {

			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master, (List<Map<String, Object>>) request.get("AcBudgetAdjust"),
					AcBudgetAdjust.class);

			request.put("AcBudgetAdjust", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

}