/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1176Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.repo.InReqRepo;
import com.pridesyserp.in.jpa.repo.InReqapprovalRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlSrlRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1176Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InReqRepo masterRepo;

	@Autowired
	InReqdtlRepo dtlRepo;

	@Autowired
	InReqdtlSrlRepo srlDtlRepo;

	@Autowired
	InReqapprovalRepo reqapprovalRepo;

	@Autowired
	IN1176Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveReq(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InReq.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);

			master = modelService.save(masterRepo, master);

			DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
			String keyDate = formatter.format(master.REQ_DATE);
			master.REQ_LIST = master.REQ_ID + " " + "(" + keyDate + ")";

			request.put(commonService.getPkName(InReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("REQ_LIST", master.REQ_LIST);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReq.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveReqDtl(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InReqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveReqDtl(InReq master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InReqdtl dtl = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.REQ_NO = master.REQ_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("REQ_NO", dtl.REQ_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (data.get("DTL_LIST") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(srlDtlRepo, dtl,
						(List<Map<String, Object>>) data.get("DTL_LIST"), InReqdtlSrl.class);

				data.put("DTL_LIST", srlDtlList);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				srlDtlRepo.deleteDtl(dtl.REQDTL_NO);
				dtlRepo.deleteById(dtl.pickNo());
			}

			responseList.add(data);
		}
		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveDtlSrl(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(srlDtlRepo, masterList, InReqdtlSrl.class);
		return response;
	}

	@Transactional
	public boolean delete(Long reqNo) {
		srlDtlRepo.delete(reqNo);
		dtlRepo.delete(reqNo);
		masterRepo.deleteById(reqNo);
		return true;
		// REQ_NO
	}

	@Transactional
	public boolean deleteDtl(Long reqDtlNo) {
		srlDtlRepo.deleteDtl(reqDtlNo);
		dtlRepo.deleteById(reqDtlNo);

		return true;
		// REQDTL_NO
	}

	@Transactional
	public Map procCreated(InReq master) {

		Map result = dao.procCreated(master);
		return result;

	}

	@Transactional
	public Map deleteApproved(InReqapproval data) {

		reqapprovalRepo.deleteByReqNo(data.REQ_NO);
		Map<String, Object> result = new HashMap();
		if (data.APPROVE_FLAG == 1) {

			result.put("REQ_STATUS", "A");
			result.put("STATUS", "Approved");

		} else if (data.APPROVE_FLAG == 0) {

			result.put("REQ_STATUS", "W");
			result.put("STATUS", "Waiting");
		}

		return result;
		// REQ_NO
	}
}
