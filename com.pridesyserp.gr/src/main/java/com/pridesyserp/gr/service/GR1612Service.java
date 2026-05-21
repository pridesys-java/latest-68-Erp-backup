package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrLayplanreq;
import com.pridesyserp.gr.jpa.entity.GrReqcutting;
import com.pridesyserp.gr.jpa.entity.InReq;
import com.pridesyserp.gr.jpa.entity.InReqdtl;
import com.pridesyserp.gr.jpa.entity.InReqdtlSrl;
import com.pridesyserp.gr.jpa.repo.GrInReqRepo;
import com.pridesyserp.gr.jpa.repo.GrInReqdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrInReqdtlSrlRepo;
import com.pridesyserp.gr.jpa.repo.GrLayplanreqRepo;
import com.pridesyserp.gr.jpa.repo.GrReqcuttingRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1612Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final GrInReqRepo masterRepo;
	private final GrInReqdtlRepo dtlRepo;
	private final GrInReqdtlSrlRepo srlRepo;
	private final GrLayplanreqRepo layplanreqRepo;
	private final AuthService auth;

	@Transactional
	public Map<String, Object> saveGrFabricInternalReq(Map<String, Object> request) {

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
			List<Map<String, Object>> dtlList = saveReqDtl(master,
					(List<Map<String, Object>>) request.get("IN_REQDTL"), InReqdtl.class);

			request.put("IN_REQDTL", dtlList);
		}
		if (request.get("GR_LAYPLANREQ") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(layplanreqRepo, master,
					(List<Map<String, Object>>) request.get("GR_LAYPLANREQ"), GrLayplanreq.class);

			request.put("GR_LAYPLANREQ", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}
	
	private <M extends Model, N extends Model> List<Map<String, Object>> saveReqDtl(InReq master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InReqdtl dtl = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.REQ_NO = dtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("REQ_NO", dtl.REQ_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			} 
			
			if (data.get("IN_REQDTL_SRL") != null) {
				List<Map<String, Object>> dtlLi = modelService.saveDtl(srlRepo, master,
						(List<Map<String, Object>>) data.get("IN_REQDTL_SRL"), InReqdtlSrl.class);

				data.put("IN_REQDTL_SRL", dtlLi);
			}
			
			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}
	

}
