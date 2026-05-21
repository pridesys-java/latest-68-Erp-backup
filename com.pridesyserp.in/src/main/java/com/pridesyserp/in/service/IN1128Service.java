package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InRecurrReq;
import com.pridesyserp.in.jpa.entity.InRecurrReqdtl;
import com.pridesyserp.in.jpa.repo.InRecurrReqRepo;
import com.pridesyserp.in.jpa.repo.InRecurrReqdtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 18 Mar 2025
 */

@Service
@RequiredArgsConstructor
public class IN1128Service {

	private final AuthService auth;
	private final SpRepo spRepo;
	private final ModelService modelService;
	private final InRecurrReqRepo masterRepo;
	private final InRecurrReqdtlRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveInRecurrReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InRecurrReq.class);
		masterData.put("IN_RECURR_REQDTL", modelService.getDtlList(request, "IN_RECURR_REQDTL", InRecurrReqdtl.class));

		ObjectMapper objectMapper = new ObjectMapper();
		InRecurrReq master = objectMapper.convertValue(masterData, InRecurrReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("P_REQ_NO", master.REQ_NO);
			map.put("P_REQ_DATE", master.REQ_DATE);
			map.put("G_COMPANY_NO", auth.getCompanyNo());
			map.put("G_USER_NO", auth.getUserNo());

			String reqId = spRepo.callFunctionString("FG_IN1128_ID", map);
			master.REQ_ID = reqId;

			master = modelService.save(masterRepo, master);
			
			request.put(commonService.getPkName(InRecurrReq.class), master.pickNo());
			request.put("REQ_ID", reqId);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InRecurrReq.class, masterData);
		}

		if (master.IN_RECURR_REQDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_RECURR_REQDTL"), InRecurrReqdtl.class);
			
			request.put("IN_RECURR_REQDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

}
