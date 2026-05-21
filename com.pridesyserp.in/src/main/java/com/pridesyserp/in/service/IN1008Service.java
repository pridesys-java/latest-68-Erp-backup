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
import com.pridesyserp.in.dao.IN1008Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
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
public class IN1008Service {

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
	InReqapprovalRepo inReqapprovalRepo;

	@Autowired
	InPurreqRepo inPurreqRepo;

	@Autowired
	InPurreqdtlRepo inPurreqDtlRepo;

	@Autowired
	IN1008Dao dao;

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
		if (request.get("SRL_BATCH_ITEM_LIST") != null) {
			masterData.put("SRL_BATCH_ITEM_LIST",
					modelService.getDtlList(request, "SRL_BATCH_ITEM_LIST", InReqdtlSrl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveDtls((List<Map<String, Object>>) request.get("DTL_LIST"),
					InReqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SRL_BATCH_ITEM_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(srlDtlRepo, master,
					(List<Map<String, Object>>) request.get("SRL_BATCH_ITEM_LIST"), InReqdtlSrl.class);

			request.put("SRL_BATCH_ITEM_LIST", dtlList);
		}

		if (request.get("InReqapproval") != null) {

			Map<String, Object> inReqapprovalMap = (Map<String, Object>) request.get("InReqapproval");
			Map<String, Object> inReqapprovalMasterData = modelService.filterByEntity(inReqapprovalMap,
					InReqapproval.class);

			InReqapproval inReqapprovalMaster = objectMapper.convertValue(inReqapprovalMasterData, InReqapproval.class);

			if (inReqapprovalMaster.SQL_STATE == Model.SQL_STATE_INSERT) {
				inReqapprovalMaster = modelService.bindAccessInfoWithNoWhenInsert(inReqapprovalMaster);
				inReqapprovalRepo.save(inReqapprovalMaster);

				inReqapprovalMap.put("APPROVAL_NO", inReqapprovalMaster.APPROVAL_NO);
				inReqapprovalMap.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				request.put("InReqapproval", inReqapprovalMap);
			} else if (inReqapprovalMaster.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(inReqapprovalMaster.pickTableName(), InReqapproval.class,
						inReqapprovalMasterData);
			} else if (inReqapprovalMaster.SQL_STATE == Model.SQL_STATE_DELETE) {
				inReqapprovalRepo.deleteById(inReqapprovalMaster.APPROVAL_NO);
			}

		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(List<Map<String, Object>> dtlList,
			Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InReqdtl dtlReq = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtlReq.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlReq);
				dtlReq = modelService.save(dtlRepo, dtlReq);

				data.put(commonService.getPkName(entityClass), dtlReq.pickNo());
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
	public InPurreq savePurchaseRequisition(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreq.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InPurreqdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreq master = objectMapper.convertValue(masterData, InPurreq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.PREQ_ID = keyDao.getId("IN_PURREQ", "PREQ_ID", null, null, "P", "4");
			master.REQ_BY = auth.getUserNo();

			master = modelService.save(inPurreqRepo, master);

			request.put(commonService.getPkName(InPurreq.class), master.pickNo());
			request.put("PREQ_ID", master.PREQ_ID);
			request.put("REQ_BY", master.REQ_BY);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			masterData.put("REQ_BY", auth.getUserNo());
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreq.class, masterData);
		}

		if (master.DTL_LIST != null) {

			for (InPurreqdtl dtl : master.DTL_LIST) {

				dtl.PREQ_NO = master.PREQ_NO;
				dao.getItemQtyList(dtl);

				if (dtl.OLD_PREQDTL_NO == null) {

					modelService.bindAccessInfoWithNoWhenInsert(dtl);
					dtl = modelService.save(inPurreqDtlRepo, dtl);

				} else {

					inPurreqDtlRepo.updateDtl(dtl.OLD_PREQDTL_NO, dtl.APPROVED_QTY, dtl.REQ_QTY, dtl.UNIT_PRICE_APROX,
							dtl.APPROX_VALUE);
				}

			}

		}

		return master;
	}

	@Transactional
	public Map<String, Object> savePurchaseRequisitionDtl(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreqdtl.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InPurreqdtl master = objectMapper.convertValue(masterData, InPurreqdtl.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(inPurreqDtlRepo, master);

			request.put(commonService.getPkName(InPurreqdtl.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreqdtl.class, masterData);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveDtlSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(srlDtlRepo, request, InReqdtlSrl.class);
		return response;
	}

	@Transactional
	public Map<String, Object> saveReqApproval(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InReqapproval.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InReqapproval master = objectMapper.convertValue(masterData, InReqapproval.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InReqapproval.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReqapproval.class, masterData);
		}

		return request;

	}

	@Transactional
	public boolean delete(Long reqNo) {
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
	public Map procGetTaskList(InReq master) {
		Map result = dao.procGetTaskList(master);
		return result;
	}

	@Transactional
	public Map procrReqStatusUpdate(InReq master) {
		Map result = dao.procrReqStatusUpdate(master);
		return result;
	}

}
