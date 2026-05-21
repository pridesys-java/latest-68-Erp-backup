/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAppsetTemplate;
import com.pridesyserp.hr.jpa.entity.HrAppsetTemplatedtl;
import com.pridesyserp.hr.jpa.repo.HrAppsetTemplateRepo;
import com.pridesyserp.hr.jpa.repo.HrAppsetTemplatedtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 10th July 2025
 */

@Service
@RequiredArgsConstructor
public class HR1227Service {

	private final ModelService modelService;
	private final HrAppsetTemplateRepo masterRepo;
	private final HrAppsetTemplatedtlRepo dtlRepo;
	private final CommonService commonService;
	
	@Transactional
	public AppResponse saveApprovalList(Map<String, Object> request) {
			String message = null;
			Map<String, Object> masterData = modelService.filterByEntity(request, HrAppsetTemplate.class);

			ObjectMapper objectMapper = new ObjectMapper();
			HrAppsetTemplate master = objectMapper.convertValue(masterData, HrAppsetTemplate.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				master = modelService.save(masterRepo, master);

				request.put(commonService.getPkName(HrAppsetTemplate.class), master.pickNo());
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				message = "Data Inserted";
			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrAppsetTemplate.class, masterData);
				message = "Data Updated";
			}

			if (request.get("HR_APPSET_TEMPLATEDTL") != null) {
				List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
						(List<Map<String, Object>>) request.get("HR_APPSET_TEMPLATEDTL"), HrAppsetTemplatedtl.class);

				request.put("HR_APPSET_TEMPLATEDTL", dtlList);
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.delete(master);
				message = "Data Deleted";
				request = null;
			}

			return AppResponse.build(HttpStatus.OK).body(request).message(message);
		}
}
