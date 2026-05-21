/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1173Dao;
import com.pridesyserp.hr.jpa.entity.HrEmpfixedelement;
import com.pridesyserp.hr.jpa.entity.HrEmppayrollIni;
import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtlIni;
import com.pridesyserp.hr.jpa.repo.HrEmpfixedelementRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrollIniRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrolldtlIniRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 31st July 2025
 */

@Service
public class HR1173Service {

	private static final Logger logger = LoggerFactory.getLogger(HR1173Service.class);

	@Autowired
	ModelService modelService;

	@Autowired
	CommonService commonService;

	@Autowired
	HrEmppayrollIniRepo masterRepo;

	@Autowired
	HrEmppayrolldtlIniRepo dtlRepo;

	@Autowired
	HrEmpfixedelementRepo fixedelementRepo;

	@Autowired
	HR1173Dao dao;

	@Transactional
	public Map<String, Object> saveHrEmppayrollIni(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HrEmppayrollIni.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrEmppayrollIni master = new HrEmppayrollIni();

		master = objectMapper.convertValue(masterData, HrEmppayrollIni.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrEmppayrollIni.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrEmppayrollIni.class, masterData);
		}

		if (request.get("HR_EMPPAYROLLDTL_INI") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("HR_EMPPAYROLLDTL_INI"), HrEmppayrolldtlIni.class);

			request.put("HR_EMPPAYROLLDTL_INI", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			dtlRepo.delete(master.EMPPAYROLL_INI_NO);
			masterRepo.deleteById(master.EMPPAYROLL_INI_NO);
		}

		return request;
	}

	public List<Map<String, Object>> saveHrEmpfixedelement(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(fixedelementRepo, dataList, HrEmpfixedelement.class);
		return response;
	}

	public Map<String, Object> saveHrEmpPayrollSetup(List<Map<String, Object>> data) {
		Map result = dao.saveHrEmpPayrollSetup(data);
		return result;
	}

	public Object savePayrollDtlUpdIns(List<Map<String, Object>> data) {
		Map result = dao.savePayrollDtlUpdIns(data);
		return result;
	}

}