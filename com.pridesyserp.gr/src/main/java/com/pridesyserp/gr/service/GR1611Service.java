package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrReqcutting;
import com.pridesyserp.gr.jpa.entity.InReq;
import com.pridesyserp.gr.jpa.entity.InReqdtl;
import com.pridesyserp.gr.jpa.repo.GrInReqRepo;
import com.pridesyserp.gr.jpa.repo.GrInReqdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrReqcuttingRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1611Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final GrInReqRepo masterRepo;
	private final GrInReqdtlRepo dtlRepo;
	private final GrReqcuttingRepo reqcuttingRepo;
	private final AuthService auth;

	@Transactional
	public Map<String, Object> saveGrInReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InReq.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			
			LocalDate today = LocalDate.now();
			String id = masterRepo.getReqId(today, auth.getCompanyNo());
			master.REQ_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("REQ_ID", master.REQ_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReq.class, masterData);
		}

		if (request.get("IN_REQDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_REQDTL"), InReqdtl.class);

			request.put("IN_REQDTL", dtlList);
		}
		if (request.get("GR_REQCUTTNG") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(reqcuttingRepo, master,
					(List<Map<String, Object>>) request.get("GR_REQCUTTNG"), GrReqcutting.class);

			request.put("GR_REQCUTTNG", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
