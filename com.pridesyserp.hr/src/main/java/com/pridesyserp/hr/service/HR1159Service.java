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
import com.pridesyserp.hr.jpa.entity.HrWorkType;
import com.pridesyserp.hr.jpa.repo.HrWorkTypeRepo;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HR1159Service {

	private static final Logger logger = LoggerFactory.getLogger(HR1159Service.class);

	private final ModelService modelService;
	private final HrWorkTypeRepo dtlRepo;
	private final CommonService commonService;
	private final AuthService auth;

	public List<Map<String, Object>> saveWorkTypeList(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, HrWorkType.class);
			dtlData.put("COMPANY_NO", auth.getCompanyNo());

			HrWorkType dtl = objectMapper.convertValue(dtlData, HrWorkType.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.COMPANY_NO = auth.getCompanyNo();

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(HrWorkType.class), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("COMPANY_NO", dtl.COMPANY_NO);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtlData.put("COMPANY_NO", auth.getCompanyNo());
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), HrWorkType.class, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

}