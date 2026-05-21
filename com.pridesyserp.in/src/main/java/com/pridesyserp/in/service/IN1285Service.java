package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1285Dao;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuanul
 */
@Service
public class IN1285Service {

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
	IN1285Dao dao;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveReq(Map<String, Object> request) {
		ObjectMapper objectMapper = new ObjectMapper();

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> responseList = new ArrayList<>();

			for (Map<String, Object> data : (List<Map<String, Object>>) request.get("DTL_LIST")) {
				Map<String, Object> dtlData = modelService.filterByEntity(data, InReqdtl.class);
				InReqdtl dtlReq = objectMapper.convertValue(dtlData, InReqdtl.class);

				if (dtlReq.SQL_STATE == Model.SQL_STATE_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(dtlReq);
					dtlReq = modelService.save(dtlRepo, dtlReq);

					data.put(commonService.getPkName(InReqdtl.class), dtlReq.pickNo());
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
					data.put("message", dtlReq.REQDTL_NO + " of DTL_LIST inserted successfully!");
					responseList.add(data);

				} else if (dtlReq.SQL_STATE == Model.SQL_STATE_INSERT) {
					commonService.updateBySqlQueryForDynamicJson(dtlReq.pickTableName(), InReqdtl.class, dtlData);
					data.put("message", dtlReq.REQDTL_NO + " of DTL_LIST updated successfully!");
					responseList.add(data);
				}

				if (request.get("SRL_BATCH_ITEM_LIST") != null) {
					List<Map<String, Object>> srlDtlList = modelService.saveDtl(srlDtlRepo, dtlReq,
							(List<Map<String, Object>>) request.get("SRL_BATCH_ITEM_LIST"), InReqdtlSrl.class);

					data.put("SRL_BATCH_ITEM_LIST", srlDtlList);
					responseList.add(data);
				}

				if (dtlReq.SQL_STATE == Model.SQL_STATE_DELETE) {
					srlDtlRepo.deleteDtl(dtlReq.REQDTL_NO);
					dtlRepo.deleteById(dtlReq.pickNo());
					
					data = new HashMap<>();
					data.put("message", dtlReq.REQDTL_NO + " of DTL_LIST deleted successfully!");
					responseList.add(data);
				}

			}
			
			request.put("DTL_LIST", responseList);
		}

		if (request.get("InReqapproval") != null) {

			Map<String, Object> approvalMap = modelService
					.filterByEntity((Map<String, Object>) request.get("InReqapproval"), InReqapproval.class);
			InReqapproval approval = objectMapper.convertValue(approvalMap, InReqapproval.class);

			if (approval.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(approval);
				approval = modelService.save(masterRepo, approval);

				approvalMap.put(commonService.getPkName(InReqdtl.class), approval.pickNo());
				approvalMap.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				approvalMap.put("Message", "InReqapproval inserted!");

			} else if (approval.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(approval.pickTableName(), InReqapproval.class,
						approvalMap);
				approvalMap.put("Message", "InReqapproval inserted!");
			}

			if (approval.SQL_STATE == Model.SQL_STATE_DELETE) {
				inReqapprovalRepo.deleteById(approval.pickNo());
				approvalMap = new HashMap<>();
				approvalMap.put("Message", "InReqapproval inserted!");
			}

			request.put("InReqapproval", approvalMap);
		}

		return request;

	}

	@Transactional
	public InPurreq savePurchaseRequisition(InPurreq master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.PREQ_ID = keyDao.getId("IN_PURREQ", "PREQ_ID", null, null, "P", "4");
		}
		master.REQ_BY = auth.getUserNo();

		master = modelService.save(inPurreqRepo, master);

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
	public InPurreqdtl savePurchaseRequisitionDtl(InPurreqdtl master) {

		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(inPurreqDtlRepo, master);
		return master;
	}

	@Transactional
	public List<InReqdtlSrl> saveDtlSrl(List<InReqdtlSrl> masterList) {

		return modelService.saveDtls(srlDtlRepo, masterList);

	}

	@Transactional
	public InReqapproval saveReqApproval(InReqapproval master) {

		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(masterRepo, master);
		return master;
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
