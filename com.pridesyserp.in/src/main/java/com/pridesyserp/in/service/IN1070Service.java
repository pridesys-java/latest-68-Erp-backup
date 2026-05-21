/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1070Dao;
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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1070Service {

	@Autowired
	AuthService auth;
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
	// IN_ITEMCOST
	@Autowired
	SpRepo spRepo;
	@Autowired
	KeyDao keyDao;
	@Autowired
	IN1070Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InTrndtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);

			// Map result = dao.PgIN1070TrnPreInsert(master, request);
//			master.TRN_ID = result.get("TRN_ID").toString();
//			master.RCV_FLAG = ParserUtils.getLong(result, "P_RCV_FLAG");

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			// dao.PgIN1070TrnPreUpdate(master, request);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {

			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);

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

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlTrn.TRN_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("TRN_NO", dtlTrn.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.inCommTrndtlPreUpdate(dtlTrn, master);

				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			}

			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = saveItemsrlDtl(master, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> srlDtlList = saveLocationDtl(master, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", srlDtlList);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {

				dao.inCommTrndtlPreDelete(dtlTrn, master);

				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.delete(dtlTrn.TRND_NO);

			}
		}

		return responseList;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveItemsrlDtl(InTrn master, InTrndtl trndtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl itemsrlDtl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (itemsrlDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				itemsrlDtl.TRND_NO = trndtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(itemsrlDtl);
				
				itemsrlDtl = modelService.save(dtlItemsrlRepo, itemsrlDtl);

				data.put(commonService.getPkName(entityClass), itemsrlDtl.pickNo());
				data.put("TRND_NO", itemsrlDtl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (itemsrlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.itemsrlPreUpdate(master, trndtl, itemsrlDtl);
				commonService.updateBySqlQueryForDynamicJson(itemsrlDtl.pickTableName(), entityClass, dtlData);
			}

			responseList.add(data);

			if (itemsrlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.itemsrlPreDelete(master, trndtl, itemsrlDtl);
				dtlItemsrlRepo.deleteById(itemsrlDtl.pickNo());
			}

		}

		return responseList;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtl(InTrn master, InTrndtl trndtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation locDtl = objectMapper.convertValue(dtlData, InLocation.class);

			if (locDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				locDtl.TRND_NO = trndtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(locDtl);

				locDtl = modelService.save(dtlLocationRepo, locDtl);

				data.put(commonService.getPkName(entityClass), locDtl.pickNo());
				data.put("TRND_NO", locDtl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (locDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.locationPreUpdate(master, trndtl, locDtl);
				commonService.updateBySqlQueryForDynamicJson(locDtl.pickTableName(), entityClass, dtlData);
			}

			responseList.add(data);

			if (locDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.locationPreDelete(master, trndtl, locDtl);
				dtlLocationRepo.deleteById(locDtl.pickNo());
			}

		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveLocation(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, request, InLocation.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, request, InItemsrl.class);
		return response;
	}

	@Transactional
	public InTrndtl deletedtl(InTrndtl master) {
		master.FLAG = 0L;
		Map result = dao.procDataDelete(master);
		master.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

		if (master.P_NO > 0) {
			dtlLocationRepo.delete(master.TRND_NO);
			dtlItemsrlRepo.delete(master.TRND_NO);
			dtlRepo.delete(master.TRND_NO);
		}

		return master;
	}

	@Transactional
	public AppResponse deleteInternalReceive(Long trnNo) {
		try {
			masterRepo.deleteById(trnNo);

			return AppResponse.build(HttpStatus.OK).body("Deleted");

		} catch (Exception e) {
			return AppResponse.build(HttpStatus.OK).body(e.getCause().getMessage());
		}

	}

}
