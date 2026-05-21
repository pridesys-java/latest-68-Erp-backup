/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1015Dao;
import com.pridesyserp.sl.jpa.entity.SlNegodocdtl;
import com.pridesyserp.sl.jpa.entity.SlNegotiation;
import com.pridesyserp.sl.jpa.entity.SlRealization;
import com.pridesyserp.sl.jpa.repo.SlNegodocdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlNegotiationRepo;
import com.pridesyserp.sl.jpa.repo.SlRealizationRepo;
import com.pridesyserp.sl.jpa.repo.SlRealpidistRepo;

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
public class SL1015Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlNegotiationRepo masterRepo;
	@Autowired
	SlNegodocdtlRepo dtlRepo;
	@Autowired
	SlRealizationRepo dtlSlRealizationRepo;

	@Autowired
	SlRealpidistRepo dtlSlRealpidistRepo;

	@Autowired
	SL1015Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSlNegotiation(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlNegotiation.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlNegodocdtl.class));
		}
		if (request.get("DTL_LIST_REEALIZATION") != null) {
			masterData.put("DTL_LIST_REEALIZATION",
					modelService.getDtlList(request, "DTL_LIST_REEALIZATION", SlRealization.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlNegotiation master = objectMapper.convertValue(masterData, SlNegotiation.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master.ORIG_SQL_STATE = master.SQL_STATE;
			master = modelService.save(masterRepo, master);
			
			request.put(commonService.getPkName(SlNegotiation.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlNegotiation.class, masterData);
		}

		master.BANKREF_LIST = "" + master.DOC_AMENDMENT + " : " + master.BANK_REF_NO.toString() + "";
		if (master.ORIG_SQL_STATE != Model.SQL_STATE_DELETE) {
			if (master.SALESCONTRACT_NO != null && master.REALIZATION_DATE != null) {
				masterRepo.update(master.REALIZATION_DATE, master.SALESCONTRACT_NO, master.BANK_REF_NO);
			}
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlNegodocdtl.class);
			
			request.put("DTL_LIST", dtlList);
		}

		if (master.DTL_LIST_REEALIZATION != null) {
			List<Map<String, Object>> dtlList = saveSlRealizationDtlListSl(master,
					(List<Map<String, Object>>) request.get("DTL_LIST_REEALIZATION"), SlRealization.class);
			
			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSlRealizationDtlListSl(SlNegotiation master,
			List<Map<String, Object>> dtlList, Class<SlRealization> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlRealization dtl = objectMapper.convertValue(dtlData, entityClass);

			dtl.ORIG_SQL_STATE = dtl.SQL_STATE;
			
			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.NEGOTIATION_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlSlRealizationRepo, dtl);
				
				data.put(commonService.getPkName(SlRealization.class), master.pickNo());
				data.put("NEGOTIATION_NO", dtl.NEGOTIATION_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				
				responseList.add(data);
				
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlSlRealizationRepo.deleteById(dtl.pickNo());
			}

			if (dtl.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {
				dao.saveRealizePostInsert(dtl);
			}

		}

		return responseList;
	}

	@Transactional
	public Map processDeleteSlNegotiation(SlNegotiation data) {

		Map result = dao.processDeleteSlNegotiation(data);
		return result;

	}

//00
	@Transactional
	public Map savePostVoucher(SlNegotiation master) {

		Map result = dao.savePostVoucher(master);
		return result;

	}

//oo
	@Transactional
	public boolean delete(Long neoNo) {
		dtlRepo.delete(neoNo);
		dtlSlRealizationRepo.delete(neoNo);
		masterRepo.deleteById(neoNo);
		return true;
		// NEGOTIATION_NO
	}

	@Transactional
	public Map procGetNegoDescr(SlNegotiation master) {

		Map result = dao.procGetNegoDescr(master);
		return result;

	}

}
