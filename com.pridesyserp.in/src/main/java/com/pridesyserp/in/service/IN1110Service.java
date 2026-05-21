/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1110Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 6th August 2025
 */

@Service
public class IN1110Service {
	@Autowired
	InTrnRepo masterRepo;

	@Autowired
	InTrndtlRepo dtlRepo;

	@Autowired
	InLocationRepo dtlLocationRepo;

	@Autowired
	InItemsrlRepo dtlItemsrlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Autowired
	private IN1110Dao dao;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = dao.getTrnId(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.TRN_NO);
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);
			
			if(dtlTrn.RCV_QTY !=null && dtlTrn.RCV_QTY < 0) {
				throw new IllegalArgumentException("Dtl data RCV_QTY = "+dtlTrn.RCV_QTY+" (negative) value not acceptable!");
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
			}

			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlItemsrlRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locationDtlList = modelService.saveDtl(dtlLocationRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locationDtlList);

			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
			}

			responseList.add(data);
		}

		return responseList;
	}

	public Object saveLocationList(List<Map<String, Object>> lsitData) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, lsitData, InLocation.class);
		return response;
	}

	public Object saveItemSrlList(List<Map<String, Object>> lsitData) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, lsitData, InItemsrl.class);
		return response;
	}

}
