package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1306Dao;
import com.pridesyserp.hr.jpa.entity.HrTransferReq;
import com.pridesyserp.hr.jpa.repo.HrTransferReqRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class HR1306Service {

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Autowired
	HrTransferReqRepo masterRepo;

	@Autowired
	HR1306Dao dao;

	@Transactional
	public Map<String, Object> saveHrTransfer(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, HrTransferReq.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrTransferReq master = objectMapper.convertValue(masterData, HrTransferReq.class);
		master = checkValidation(request, master);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRANSFER_REQ_ID = dao.getTransferReqId(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrTransferReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRANSFER_REQ_ID", master.TRANSFER_REQ_ID);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrTransferReq.class, masterData);
			message = "Data Updated";
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
			message = "Data Deleted";
			request = null;
		}

		return request;
	}

	public AppResponse saveHrTransferMass(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, HrTransferReq.class);
		return AppResponse.build(HttpStatus.OK).body(response).message("Data Updated");
	}

	public HrTransferReq checkValidation(Map<String, Object> request, HrTransferReq master) {
		Long oldBasic = dao.getOldBasic(master.EMP_NO, master.TRANSFER_DATE);
		Long oldGross = dao.getOldGross(master.EMP_NO, master.TRANSFER_DATE);

		master.NEW_COMPANY_NO = master.NEW_COMPANY_NO == null && master.OLD_COMPANY_NO != null ? master.OLD_COMPANY_NO
				: 0L;
		master.NEW_HR_TYPE = master.NEW_HR_TYPE == null && master.OLD_HR_TYPE != null ? master.OLD_HR_TYPE : 0L;
		master.NEW_EMP_TYPE = master.NEW_EMP_TYPE == null && master.OLD_EMP_TYPE != null ? master.OLD_EMP_TYPE : 0L;
		master.NEW_JOBTYPE_NO = master.NEW_JOBTYPE_NO == null && master.OLD_JOBTYPE_NO != null ? master.OLD_JOBTYPE_NO
				: 0L;
		master.NEW_BUNO = master.NEW_BUNO == null && master.OLD_BUNO != null ? master.OLD_BUNO : 0L;
		master.NEW_JOBLOC_NO = master.NEW_JOBLOC_NO == null && master.OLD_JOBLOC_NO != null ? master.OLD_JOBLOC_NO : 0L;
		master.NEW_DEFAULT_SHIFT_NO = master.NEW_DEFAULT_SHIFT_NO == null && master.OLD_DEFAULT_SHIFT_NO != null
				? master.OLD_DEFAULT_SHIFT_NO
				: 0L;
		master.NEW_JOBTITLE = master.NEW_JOBTITLE == null && master.OLD_JOBTITLE != null ? master.OLD_JOBTITLE : 0L;
		master.NEW_SCALE_NO = master.NEW_SCALE_NO == null && master.OLD_SCALE_NO != null ? master.OLD_SCALE_NO : 0L;
		master.NEW_BASIC = master.NEW_BASIC == null && oldBasic != null ? oldBasic : 0L;
		master.NEW_GROSS = master.NEW_GROSS == null && oldGross != null ? oldGross : 0L;

		if (master.OLD_COMPANY_NO != master.NEW_COMPANY_NO && master.NEW_DEFAULT_SHIFT_NO == null) {
			throw new IllegalArgumentException("Please select shift!");
		} else if (master.NEW_DEFAULT_SHIFT_NO == null) {
			master.NEW_DEFAULT_SHIFT_NO = master.OLD_DEFAULT_SHIFT_NO;
		}

		if (master.OLD_COMPANY_NO != master.NEW_COMPANY_NO
				&& ((master.CHK_NO_LINE == null || master.CHK_NO_LINE == 0L) && master.NEW_LINE_NO == null)) {
			throw new IllegalArgumentException("Please select Line!");
		} else if (master.NEW_LINE_NO == null) {
			master.NEW_LINE_NO = master.OLD_LINE_NO;
		}

		if (master.TRANSFER_TYPE.equalsIgnoreCase("PROMOTION")) {
			if ((master.ACTUAL_INCR_ON == null && master.INCR_AMT != null)
					|| (master.ACTUAL_INCR_ON != null && master.INCR_AMT == null)) {
				master.ACTUAL_INCR_ON = null;
				master.INCR_AMT = null;
				master.NEW_BASIC = master.OLD_BASIC;
				master.NEW_GROSS = master.OLD_GROSS;

			}
		}

		return master;
	}

	@Transactional
	public List<Map<String, Object>> saveHrTransferList(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> response = saveHrTransfer(data);
			responseList.add(response);
		}

		return responseList;
	}

}
