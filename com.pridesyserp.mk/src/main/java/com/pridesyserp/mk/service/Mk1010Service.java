/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.mk.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.mk.jpa.entity.MkOrgPriv;
import com.pridesyserp.mk.jpa.entity.MkOrgPrivUsers;
import com.pridesyserp.mk.jpa.repo.MkOrgPrivRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgPrivUsersRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 16 October 2025
 */

@Service
@RequiredArgsConstructor
public class Mk1010Service {

	private final ModelService modelService;
	private final MkOrgPrivRepo masterRepo;
	private final MkOrgPrivUsersRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveOrgPriv(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, MkOrgPriv.class);
		ObjectMapper objectMapper = new ObjectMapper();
		MkOrgPriv master = objectMapper.convertValue(masterData, MkOrgPriv.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(MkOrgPriv.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), MkOrgPriv.class, masterData);
		}

		if (request.get("MK_ORG_PRIV_USERS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("MK_ORG_PRIV_USERS"), MkOrgPrivUsers.class);

			request.put("MK_ORG_PRIV_USERS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

}
