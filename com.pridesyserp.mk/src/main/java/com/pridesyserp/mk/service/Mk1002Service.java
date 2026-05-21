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
import com.pridesyserp.mk.jpa.entity.MkGovEmp;
import com.pridesyserp.mk.jpa.entity.MkOrgFollowupActions;
import com.pridesyserp.mk.jpa.entity.MkOrgProjects;
import com.pridesyserp.mk.jpa.entity.MkOrganization;
import com.pridesyserp.mk.jpa.entity.MkProjectsparticipator;
import com.pridesyserp.mk.jpa.repo.MkGovEmpRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgProjectsRepo;
import com.pridesyserp.mk.jpa.repo.MkOrganizationRepo;
import com.pridesyserp.mk.jpa.repo.MkProjectsparticipatorRepo;

import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 21 October 2025
 */

@Service
@RequiredArgsConstructor
public class Mk1002Service {

	private final ModelService modelService;
	private final MkOrganizationRepo masterRepo;
	private final MkOrgProjectsRepo orgProjectsRepo;
	private final MkGovEmpRepo govEmpRepo;
	private final MkProjectsparticipatorRepo projectsparticipatorRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveOrganization(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, MkOrganization.class);
		ObjectMapper objectMapper = new ObjectMapper();
		MkOrganization master = objectMapper.convertValue(masterData, MkOrganization.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.ORG_ID = "C_" + master.ORG_NO;
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(MkOrganization.class), master.pickNo());
			request.put("ORG_ID", master.ORG_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), MkOrganization.class, masterData);
		}

		if (request.get("MK_ORG_PROJECTS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(orgProjectsRepo, master,
					(List<Map<String, Object>>) request.get("MK_ORG_PROJECTS"), MkOrgProjects.class);

			request.put("MK_ORG_PROJECTS", dtlList);
		}

		if (request.get("MK_GOV_EMP") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(govEmpRepo, master,
					(List<Map<String, Object>>) request.get("MK_GOV_EMP"), MkGovEmp.class);

			request.put("MK_GOV_EMP", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveProjectsparticipator(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(projectsparticipatorRepo, request,
				MkProjectsparticipator.class);
		return response;
	}

}
