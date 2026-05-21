/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaSubMenu;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Muhaiminul Islam
 */

@Service
@RequiredArgsConstructor
public class SA1049Service {

	private final ModelService modelService;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> update(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaSubMenu.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaSubMenu master = objectMapper.convertValue(masterData, SaSubMenu.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaSubMenu.class, masterData);
		}

		return request;
	}

}
