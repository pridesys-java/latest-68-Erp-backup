/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaFactorSetup;
import com.pridesyserp.sa.jpa.repo.SaFactorSetupRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * @author Md. Muhaiminul Islam
 */

@Service
@RequiredArgsConstructor
public class SA1038Service {

	private final ModelService modelService;
	private final KeyDao keyDao;
	private final SaFactorSetupRepo masterRepo;
	private final CommonService commonService;

	public List<Map<String, Object>> saveSaFactorSetup(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, SaFactorSetup.class);
			SaFactorSetup master = objectMapper.convertValue(dtlData, SaFactorSetup.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				master.FACTOR_ID = keyDao.getId("SA_BENEFITFACTOR", "FACTOR_ID", 1L);
				master = modelService.save(masterRepo, master);

				data.put(commonService.getPkName(SaFactorSetup.class), master.pickNo());
				data.put("FACTOR_ID", master.FACTOR_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaFactorSetup.class, dtlData);
				responseList.add(data);
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.deleteById(master.pickNo());
			}

		}

		return responseList;
	}

}
