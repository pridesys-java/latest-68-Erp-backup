/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1295Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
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
 * @author ASIF AHMED (17-Jan-2022)
 */
@Service
public class IN1295Service {

    @Autowired
    IN1295Dao dao;

    @Autowired
    KeyDao keyDao;

    @Autowired
    InReqdtlSrlRepo srlDtlRepo;

    @Autowired
    InReqdtlRepo dtlRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    InReqapprovalRepo inReqapprovalRepo;

    @Autowired
    InReqRepo masterRepo;
    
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
    public Map procGetPurStatusUpdate(Map<String, Object> data) {

        return dao.procGetPurStatusUpdate(data);

    }

}
