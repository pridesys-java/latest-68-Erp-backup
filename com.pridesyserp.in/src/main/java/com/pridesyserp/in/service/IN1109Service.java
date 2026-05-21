/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1109Dao;
import com.pridesyserp.in.jpa.entity.InLoanorder;
import com.pridesyserp.in.jpa.entity.InLoanorderdtl;
import com.pridesyserp.in.jpa.entity.InLoanreqdtl;
import com.pridesyserp.in.jpa.repo.InLoanorderRepo;
import com.pridesyserp.in.jpa.repo.InLoanorderdtlRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.sql.DataSource;
import java.sql.Connection;
/**
 *
 * @author LENOVO
 */
@Service
public class IN1109Service {

	@Autowired
	AuthService auth;

	@Autowired
	InLoanorderRepo masterRepo;

	@Autowired
	InLoanorderdtlRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1109Dao dao;

	@Autowired
	private CommonService commonService;
	
	

	@Transactional
	public Map<String, Object> saveLoanorder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InLoanorder.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InLoanorderdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InLoanorder master = objectMapper.convertValue(masterData, InLoanorder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			if (master.LO_ID == null || master.LO_ID == "") {
				master.CUSTOMER_ID=request.get("CUSTOMER_ID") !=null ? request.get("CUSTOMER_ID").toString() : null ;
				master.LO_ID = dao.getLoId(master);
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InLoanorder.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("LO_ID", master.LO_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InLoanorder.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InLoanorderdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.LO_NO);
		}

		return request;

	}

	@Transactional
	public List<Map<String, Object>> saveLoanOrderDtl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, request, InLoanorderdtl.class);
		return response;
	}

	@Transactional
	public boolean deleteLoanOrder(Long loNo) {

		dtlRepo.delete(loNo);
		masterRepo.deleteById(loNo);
		return true;
		// LO_NO

	}

	@Transactional
	public Map getPrice(InLoanorder master) {
		Map result = dao.getPrice(master);
		return result;

	}

	@Transactional
	public Map procCreateAmentment(Long loNo) {
		Map result = dao.procCreateAmentment(loNo);
		return result;

	}

}
