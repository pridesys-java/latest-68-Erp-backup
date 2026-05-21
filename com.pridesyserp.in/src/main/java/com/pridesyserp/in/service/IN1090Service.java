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
import com.pridesyserp.in.dao.IN1090Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.repo.InReqRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlSrlRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author LENOVO
 */

@Service
public class IN1090Service {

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
	IN1090Dao dao;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InReq.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InReqdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.REQ_STATUS = "W";
			Long reqNo = master.REQ_NO;

			//dao.setVpd(0L);

			master.REQ_ID = dao.getInReqId(master);
			//dao.setVpd(auth.getCompanyNo());

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("REQ_STATUS", master.REQ_STATUS);
			request.put("REQ_ID", master.REQ_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReq.class, masterData);
		}

		DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String keyDate = formatter.format(master.REQ_DATE);
		master.REQ_LIST = master.REQ_ID + " " + "(" + keyDate + ")";

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveDtls(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InReqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(Map<String, Object> request,
			InReq master, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InReqdtl dtlReq = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtlReq.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlReq);
				dtlReq.REQ_NO = master.REQ_NO;
				dtlReq = modelService.save(dtlRepo, dtlReq);

				data.put(commonService.getPkName(entityClass), dtlReq.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("REQ_NO", dtlReq.REQ_NO);

				responseList.add(data);

			} else if (dtlReq.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlReq.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			}

			if (request.get("SRL_BATCH_ITEM_LIST") != null) {
				List<Map<String, Object>> batchDtlList = modelService.saveDtl(srlDtlRepo, master,
						(List<Map<String, Object>>) request.get("SRL_BATCH_ITEM_LIST"), InReqdtlSrl.class);

				request.put("SRL_BATCH_ITEM_LIST", batchDtlList);
			}

			if (dtlReq.SQL_STATE == Model.SQL_STATE_DELETE) {
				srlDtlRepo.deleteDtl(dtlReq.REQDTL_NO);
				dtlRepo.deleteById(dtlReq.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveDtlSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(srlDtlRepo, request, InReqdtlSrl.class);
		return response;
	}

	@Transactional
	public boolean delete(Long reqNo) {
		srlDtlRepo.delete(reqNo);
		dtlRepo.delete(reqNo);
		masterRepo.deleteById(reqNo);
		dao.preDelete(reqNo);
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
	public Map saveApproved(InReq master) {

		Map result = dao.saveApproved(master);
		return result;

	}

	@Transactional
	public Map procCreated(InReq master) {

		Map result = dao.procCreated(master);
		return result;

	}

	@Transactional
	public Map procSettlement(InReq master) {

		Map result = dao.procSettlement(master);
		return result;

	}

}
