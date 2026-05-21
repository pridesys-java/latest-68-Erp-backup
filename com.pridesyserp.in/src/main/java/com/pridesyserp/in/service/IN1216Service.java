package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1216Dao;
import com.pridesyserp.in.jpa.entity.InBillPayment;
import com.pridesyserp.in.jpa.entity.InBillPaymentdist;
import com.pridesyserp.in.jpa.entity.InBillPaymentdtl;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.repo.InPurReqApprovalRepo;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqsupplierRepo;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
public class IN1216Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InPurreqRepo masterRepo;

	@Autowired
	InPurreqdtlRepo dtlRepo;

	@Autowired
	InPurreqsupplierRepo purReqSupplierRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	InPurreqsupplierRepo dtlSupplierRepo;

	@Autowired
	InPurReqApprovalRepo purReqApprovalRepo;

	@Autowired
	IN1216Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveInPurreq(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreq.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreq master = objectMapper.convertValue(masterData, InPurreq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.PREQ_ID = dao.getPkId(null, master.PREQ_DATE);
			master.PREQ_STAT = "W";

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPurreq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("PREQ_ID", master.PREQ_ID);
			request.put("PREQ_STAT", master.PREQ_STAT);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreq.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

}
