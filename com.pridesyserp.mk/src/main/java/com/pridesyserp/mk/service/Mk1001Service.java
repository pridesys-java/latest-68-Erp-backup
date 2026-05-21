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
import com.pridesyserp.mk.dao.Mk1001Dao;
import com.pridesyserp.mk.jpa.entity.MkOrgAddress;
import com.pridesyserp.mk.jpa.entity.MkOrgContactInfo;
import com.pridesyserp.mk.jpa.entity.MkOrgFollowupSch;
import com.pridesyserp.mk.jpa.entity.MkOrgManagement;
import com.pridesyserp.mk.jpa.entity.MkOrgPrideBusiness;
import com.pridesyserp.mk.jpa.entity.MkOrgProjects;
import com.pridesyserp.mk.jpa.entity.MkOrganization;
import com.pridesyserp.mk.jpa.repo.MkOrgAddressRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgContactInfoRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgFollowupSchRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgManagementRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgPrideBusinessRepo;
import com.pridesyserp.mk.jpa.repo.MkOrgProjectsRepo;
import com.pridesyserp.mk.jpa.repo.MkOrganizationRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 16 November 2025
 */

@Service
@RequiredArgsConstructor
public class Mk1001Service {

	private final ModelService modelService;
	private final MkOrganizationRepo masterRepo;
	private final MkOrgProjectsRepo orgProjectsRepo;
	private final CommonService commonService;
	private final MkOrgContactInfoRepo contactInfoRepo;
	private final MkOrgAddressRepo addressRepo;
	private final MkOrgManagementRepo managementRepo;
	private final MkOrgPrideBusinessRepo prideBusinessRepo;
	private final MkOrgFollowupSchRepo followupSchRepo;
	private final Mk1001Dao dao;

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

		if (request.get("MK_ORG_CONTACT_INFO") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(contactInfoRepo, master,
					(List<Map<String, Object>>) request.get("MK_ORG_CONTACT_INFO"), MkOrgContactInfo.class);

			request.put("MK_ORG_CONTACT_INFO", dtlList);
		}

		if (request.get("MK_ORG_ADDRESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(addressRepo, master,
					(List<Map<String, Object>>) request.get("MK_ORG_ADDRESS"), MkOrgAddress.class);

			request.put("MK_ORG_ADDRESS", dtlList);
		}

		if (request.get("MK_ORG_MANAGEMENT") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(managementRepo, master,
					(List<Map<String, Object>>) request.get("MK_ORG_MANAGEMENT"), MkOrgManagement.class);

			request.put("MK_ORG_MANAGEMENT", dtlList);
		}

		if (request.get("MK_ORG_PRIDE_BUSINESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(prideBusinessRepo, master,
					(List<Map<String, Object>>) request.get("MK_ORG_PRIDE_BUSINESS"), MkOrgPrideBusiness.class);

			request.put("MK_ORG_PRIDE_BUSINESS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public Map<String, Object> saveOrgFollowupSch(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, MkOrgFollowupSch.class);
		ObjectMapper objectMapper = new ObjectMapper();
		MkOrgFollowupSch master = objectMapper.convertValue(masterData, MkOrgFollowupSch.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			dao.followupSchPreInsert(request, master);
			master = modelService.save(followupSchRepo, master);

			request.put(commonService.getPkName(MkOrgFollowupSch.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.followupSchPreUpdate(request, master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), MkOrgFollowupSch.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			followupSchRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
