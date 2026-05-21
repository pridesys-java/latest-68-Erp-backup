package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1299Dao;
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
 * @author rajuan
 */
@Service
public class IN1299Service {

	@Autowired
	private ModelService modelService;
	@Autowired
	private InReqRepo masterRepo;
	@Autowired
	private InReqdtlRepo dtlRepo;

	@Autowired
	private InReqdtlSrlRepo srlDtlRepo;
	@Autowired
	private InReqapprovalRepo approvalRepo;

	@Autowired
	private IN1299Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveReq(Map<String, Object> request) {
		String message = "Data not changed.";

		Map<String, Object> masterData = modelService.filterByEntity(request, InReq.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master.REQ_ID = keyDao.getId("IN_REQ", "REQ_ID", master.REQ_NO, null, null, null);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("REQ_ID", master.REQ_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReq.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InReqdtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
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
			InReqdtl dtl = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.REQ_NO = master.REQ_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("REQ_NO", dtl.REQ_NO);
				data.put("message", dtl.REQDTL_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				data.put("message", dtl.REQDTL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (data.get("SRL_BATCH_ITEM_LIST") != null) {
				List<Map<String, Object>> locDtlList = modelService.saveDtl(srlDtlRepo, dtl,
						(List<Map<String, Object>>) data.get("SRL_BATCH_ITEM_LIST"), InReqdtlSrl.class);

				data.put("SRL_BATCH_ITEM_LIST", locDtlList);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
				data.put("message", dtl.REQDTL_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	public Map procMainSubmit(Map<String, Object> data) {
		return dao.procMainSubmit(data);
	}

	@Transactional
	public List<InReqapproval> saveApprovalList(List<InReqapproval> approvalList) {

		List<InReqapproval> resultApprovalList = new ArrayList();

		if (!approvalList.isEmpty()) {

			InReqapproval inReqApproval = approvalList.get(0);

			List approvalNoList = approvalRepo.findAllApprovalNoByReqNo(inReqApproval.REQ_NO);

			if (!approvalNoList.isEmpty()) {
				approvalNoList.forEach(approvalNo -> {
					approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
				});
			}

		} else {
			approvalRepo.deleteAll();
		}
//        approvalNoList = approvalRepo.findAllApprovalNoByReqNo(inReqApproval.REQ_NO);

		for (InReqapproval approval : approvalList) {
			approval.NAME = approval.STATUS_NAME;
			modelService.bindAccessInfoWithNoWhenInsert(approval);
			approval = modelService.save(approvalRepo, approval);
			resultApprovalList.add(approval);
		}

		return resultApprovalList;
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
