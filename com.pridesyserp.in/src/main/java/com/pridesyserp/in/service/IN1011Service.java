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
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1011Dao;
import com.pridesyserp.in.dao.IN1027Dao;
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
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

/**
 *
 * @author Pridesys
 */

@Service
@RequiredArgsConstructor
public class IN1011Service {

	private final InTrnRepo masterRepo;
	private final InTrndtlRepo dtlRepo;
	private final InLocationRepo dtlLocationRepo;
	private final InItemsrlRepo dtlItemsrlRepo;
	private final ModelService modelService;
	private final IN1011Dao dao;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> savePurchaseReceive(Map<String, Object> request) {

		ObjectMapper objectMapper = new ObjectMapper();
		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InTrndtl.class));

		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			String id = dao.getTrnId(master);
			master.TRN_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveInTrnDtl(master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInTrnDtl(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				dtlData.put("DTL_LIST_ITEM_SRL", modelService.getDtlList(data, "DTL_LIST_ITEM_SRL", InItemsrl.class));
			}
			if (data.get("DTL_LIST_LOCATION") != null) {
				dtlData.put("DTL_LIST_LOCATION", modelService.getDtlList(data, "DTL_LIST_LOCATION", InLocation.class));
			}
			InTrndtl dtl = objectMapper.convertValue(dtlData, InTrndtl.class);

			dtl.ORIG_SQL_STATE = dtl.SQL_STATE;

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRN_NO", dtl.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (dtl.DTL_LIST_ITEM_SRL != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlItemsrlRepo, dtl,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (dtl.DTL_LIST_LOCATION != null) {
				List<Map<String, Object>> locationDtlList = modelService.saveDtl(dtlLocationRepo, dtl,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locationDtlList);

			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.TRND_NO);
			}

			responseList.add(data);
		}
		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveInLocation(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, request, InLocation.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInItemsrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, request, InItemsrl.class);
		return response;
	}

}
