/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1046Dao;
import com.pridesyserp.hr.jpa.entity.HrEmpExitchecklist;
import com.pridesyserp.hr.jpa.entity.HrFstran;
import com.pridesyserp.hr.jpa.entity.HrFstrandtl;
import com.pridesyserp.hr.jpa.repo.HrEmpExitchecklistRepo;
import com.pridesyserp.hr.jpa.repo.HrFstranRepo;
import com.pridesyserp.hr.jpa.repo.HrFstrandtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * Final Settlement Statement
 */

@Service
@RequiredArgsConstructor
public class HR1046Service {
	private final ModelService modelService;
	private final HrFstranRepo masterRepo;
	private final HrFstrandtlRepo hrFstrandtlRepo;
	private final HR1046Dao dao;
	private final CommonService commonService;
	private final HrEmpExitchecklistRepo empExitchecklistRepo;

	@Transactional
	public List<Map<String, Object>> saveFsTran(List<Map<String, Object>> requestList) {

		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> request : requestList) {

			Map<String, Object> masterData = modelService.filterByEntity(request, HrFstran.class);
			HrFstran master = objectMapper.convertValue(masterData, HrFstran.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

				master = modelService.bindAccessInfoWithNoWhenInsert(master);

				Map result = dao.hr1046FsTranPreInser(request);

				if (result != null && result.get("P_OUT_STATUS_NO") != null) {
					master.STATUS_NO = Double.valueOf(result.get("P_OUT_STATUS_NO").toString());
				}
				if (result != null && result.get("P_OUT_NEXT_STATUS_NO") != null) {
					master.NEXT_STATUS_NO = Double.valueOf(result.get("P_OUT_NEXT_STATUS_NO").toString());
				}
				if (result != null && result.get("P_OUT_APPSET_NO") != null) {
					master.APPSET_NO = Long.valueOf(result.get("P_OUT_APPSET_NO").toString());
				}

				master = modelService.save(masterRepo, master);
				dao.postInsertFstran(master);

				request.put(commonService.getPkName(HrFstran.class), master.pickNo());
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrFstran.class, masterData);
			}

			if (request.get("HR_FSTRANDTL") != null) {
				List<Map<String, Object>> dtlList = modelService.saveDtl(hrFstrandtlRepo, master,
						(List<Map<String, Object>>) request.get("HR_FSTRANDTL"), HrFstrandtl.class);

				request.put("HR_FSTRANDTL", dtlList);
			}
			if (request.get("HR_EMP_EXITCHECKLIST") != null) {
				List<Map<String, Object>> dtlList = modelService.saveDtl(empExitchecklistRepo, master,
						(List<Map<String, Object>>) request.get("HR_EMP_EXITCHECKLIST"), HrEmpExitchecklist.class);

				request.put("HR_EMP_EXITCHECKLIST", dtlList);
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.deleteById(master.pickNo());
				dao.hr1046PostInsert(master);
			}
		}

		return requestList;
	}

}
