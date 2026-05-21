/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaMailObjective;
import com.pridesyserp.sa.jpa.entity.SaMailUser;
import com.pridesyserp.sa.jpa.entity.SaMailUserCompany;
import com.pridesyserp.sa.jpa.entity.SaMailUserGroup;
import com.pridesyserp.sa.jpa.entity.SaMailUserJobLocation;
import com.pridesyserp.sa.jpa.entity.SaMailUserJobTitle;
import com.pridesyserp.sa.jpa.entity.SaMailUserJobType;
import com.pridesyserp.sa.jpa.repo.SaMailObjectiveRepo;
import com.pridesyserp.sa.jpa.repo.SaMailUserCompanyRepo;
import com.pridesyserp.sa.jpa.repo.SaMailUserGroupRepo;
import com.pridesyserp.sa.jpa.repo.SaMailUserJobLocationRepo;
import com.pridesyserp.sa.jpa.repo.SaMailUserJobTitleRepo;
import com.pridesyserp.sa.jpa.repo.SaMailUserJobTypeRepo;
import com.pridesyserp.sa.jpa.repo.SaMailUserRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Muhaiminul Islam
 */

@Service
public class SA1050Service {

	@Autowired
	ModelService modelService;

	@Autowired
	SaMailObjectiveRepo masterRepo;

	@Autowired
	SaMailUserGroupRepo userGroupRepo;

	@Autowired
	SaMailUserRepo userRepo;

	@Autowired
	SaMailUserCompanyRepo userCompanyRepo;

	@Autowired
	SaMailUserJobTitleRepo jobTitleRepo;

	@Autowired
	SaMailUserJobLocationRepo jobLocationRepo;

	@Autowired
	SaMailUserJobTypeRepo jobTypeRepo;

	@Autowired
	CommonService commonService;

	@Transactional
	public Map<String, Object> saveMaster(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaMailObjective.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaMailObjective master = objectMapper.convertValue(masterData, SaMailObjective.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaMailObjective.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaMailObjective.class, masterData);
		}

		if (request.get("SaMailUserGroup") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(userGroupRepo, master,
					(List<Map<String, Object>>) request.get("SaMailUserGroup"), SaMailUserGroup.class);

			request.put("SaMailUserGroup", list);
		}

		if (request.get("SaMailUser") != null) {
			List<Map<String, Object>> list = saveMailUserList(master,
					(List<Map<String, Object>>) request.get("SaMailUser"), SaMailUser.class);

			request.put("SaMailUser", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveMailUserList(SaMailObjective master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SaMailUser dtl = objectMapper.convertValue(dtlData, SaMailUser.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.MAILOBJECTIVE_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(userRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("MAILOBJECTIVE_NO", dtl.MAILOBJECTIVE_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (data.get("SaMailUserCompany") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(userCompanyRepo, master,
						(List<Map<String, Object>>) data.get("SaMailUserCompany"), SaMailUserCompany.class);

				data.put("SaMailUserCompany", list);
			}

			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				userRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

	@Transactional
	public Map<String, Object> saveChild(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaMailUserCompany.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaMailUserCompany master = objectMapper.convertValue(masterData, SaMailUserCompany.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(userRepo, master);

			request.put(commonService.getPkName(SaMailUserCompany.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaMailUserCompany.class, masterData);
		}

		if (request.get("SaMailUserJobTitle") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(jobTitleRepo, master,
					(List<Map<String, Object>>) request.get("SaMailUserJobTitle"), SaMailUserJobTitle.class);

			request.put("SaMailUserJobTitle", list);
		}
		if (request.get("SaMailUserJobLocation") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(jobLocationRepo, master,
					(List<Map<String, Object>>) request.get("SaMailUserJobLocation"), SaMailUserJobLocation.class);

			request.put("SaMailUserJobLocation", list);
		}
		if (request.get("SaMailUserJobType") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(jobTypeRepo, master,
					(List<Map<String, Object>>) request.get("SaMailUserJobType"), SaMailUserJobType.class);

			request.put("SaMailUserJobType", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			userRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
