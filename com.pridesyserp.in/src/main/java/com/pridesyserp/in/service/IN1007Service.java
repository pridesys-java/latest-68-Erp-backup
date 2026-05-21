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
import com.pridesyserp.in.dao.IN1007Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.repo.InReqRepo;
import com.pridesyserp.in.jpa.repo.InReqapprovalRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlSrlRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
public class IN1007Service {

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
	InReqapprovalRepo approvalRepo;

	@Autowired
	IN1007Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InReq.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReq.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InReqdtl.class);
			request.put("DTL_LIST", dtlList);
		}

		if (request.get("SRL_BATCH_ITEM_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(srlDtlRepo, master,
					(List<Map<String, Object>>) request.get("SRL_BATCH_ITEM_LIST"), InReqdtlSrl.class);
			request.put("SRL_BATCH_ITEM_LIST", dtlList);
		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InReq master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InReqdtl dtlReq = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtlReq.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlReq.REQ_NO = master.REQ_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlReq);
				dtlReq = modelService.save(dtlRepo, dtlReq);

				data.put(commonService.getPkName(entityClass), dtlReq.pickNo());
				data.put("REQ_NO", dtlReq.REQ_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlReq.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlReq.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtlReq.SQL_STATE == Model.SQL_STATE_DELETE) {
				srlDtlRepo.deleteDtl(dtlReq.REQDTL_NO);
				dtlRepo.deleteById(dtlReq.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long reqNo) {
		List approvalList = approvalRepo.findAllApprovalNoByReqNo(reqNo);
		if (!approvalList.isEmpty()) {
			approvalRepo.deleteByReqNo(reqNo);
		}

		srlDtlRepo.delete(reqNo);
		dtlRepo.delete(reqNo);
		masterRepo.deleteById(reqNo);
		return true;
	}

	@Transactional
	public boolean deleteDtl(Long reqDtlNo) {
		srlDtlRepo.deleteDtl(reqDtlNo);
		dtlRepo.deleteById(reqDtlNo);
		return true;
	}

	@Transactional
	public Map procApproved(InReq master) {
		Map result = dao.procApproved(master);
		return result;
	}

	@Transactional
	public Map procrCreateForwardedReq(InReq master) {
		Map result = dao.procrCreateForwardedReq(master);
		return result;
	}

	@Transactional
	public List<Map<String, Object>> saveDtlSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(srlDtlRepo, request, InReqdtlSrl.class);
		return response;
	}

	@Transactional
	public Map procSubmitReq(Map<String, Object> data) {
		Map result = dao.procSubmitReqDao(data);
		return result;
	}

	@Transactional
	public List<Map<String, Object>> saveApprovalList(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> responseList = new ArrayList<>();
		Map<String, Object> request = masterList.get(0);
		Map<String, Object> masterData = modelService.filterByEntity(request, InReqapproval.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InReqapproval inReqApproval = objectMapper.convertValue(masterData, InReqapproval.class);
		List approvalNoList = approvalRepo.findAllApprovalNoByReqNo(inReqApproval.REQ_NO);

		if (!approvalNoList.isEmpty()) {
			approvalNoList.forEach(approvalNo -> {
				approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
			});
		}

		for (Map<String, Object> data : masterList) {
			Map<String, Object> approvalData = modelService.filterByEntity(data, InReqapproval.class);
			InReqapproval approval = objectMapper.convertValue(approvalData, InReqapproval.class);
			approvalData.put("NAME", data.get("STATUS_NAME"));

			if (approval.SQL_STATE == Model.SQL_STATE_INSERT) {
				approval.NAME = approval.STATUS_NAME;
				modelService.bindAccessInfoWithNoWhenInsert(approval);
				approval = modelService.save(approvalRepo, approval);

				data.put(commonService.getPkName(InReqapproval.class), approval.pickNo());
				data.put("NAME", approval.NAME);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (approval.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(approval.pickTableName(), InReqapproval.class,
						approvalData);
				responseList.add(data);
			} else if (approval.SQL_STATE == Model.SQL_STATE_DELETE) {
				approvalRepo.delete(approval);
			}
		}

		return responseList;
	}

	@Transactional
	public void procPostInsert(Map<String, Object> data) {

		// check if already exist in child approval table
		boolean isExist = dao.checkIfChildExist(data);

		if (isExist == false) {
			dao.procPostInsert(data);
		}
	}
}
