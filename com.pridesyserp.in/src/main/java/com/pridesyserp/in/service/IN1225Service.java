/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1089Dao;
import com.pridesyserp.in.jpa.entity.InBillPayment;
import com.pridesyserp.in.jpa.entity.InBillPaymentdist;
import com.pridesyserp.in.jpa.entity.InBillPaymentdtl;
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
public class IN1225Service {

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
	@Autowired
	IN1089Dao dao;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse save(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", null, null, "IN_1225", null);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveTrnDtls(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveTrnDtls(Map<String, Object> request,
			InTrn master, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("TRN_NO", dtlTrn.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dtlData.put("TRN_NO", master.TRN_NO);
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
				}

				data.put("TRN_DATE", master.TRN_DATE);
				data.put("CURR_BU", master.CURR_BU);
				data.put("FLAG", 1L);
				data.put("P_NO", dtlTrn.P_NO);

				responseList.add(data);
			}

			if (request.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> locationDtlList = modelService.saveDtl(dtlItemsrlRepo,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				request.put("DTL_LIST_ITEM_SRL", locationDtlList);

			}

			if (request.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locationDtlList = modelService.saveDtl(dtlLocationRepo,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				request.put("DTL_LIST_LOCATION", locationDtlList);

			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					dtlLocationRepo.delete(dtlTrn.TRND_NO);
					dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
					dtlRepo.deleteById(dtlTrn.TRND_NO);
				}

				data.put("TRN_DATE", master.TRN_DATE);
				data.put("CURR_BU", master.CURR_BU);
				data.put("FLAG", 1L);
				data.put("P_NO", dtlTrn.P_NO);

			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveLocation(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, masterList, InLocation.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, masterList, InItemsrl.class);
		return response;
	}

	@Transactional
	public boolean deleteItemSrl(Long trndNo, Long itemNo) {
		dtlItemsrlRepo.deleteByTrndNoItemNo(trndNo, itemNo);
		return true;
	}

	@Transactional
	public boolean deleteByTrnNo(Long trnNo) {
		dtlLocationRepo.deleteByTrnNo(trnNo);
		dtlItemsrlRepo.deleteByTrnNo(trnNo);
		dtlRepo.deleteByTrnNo(trnNo);
		masterRepo.deleteById(trnNo);

		return true;
		// TRN_NO
	}

	@Transactional
	public boolean deleteByTrndNo(Long trndNo) {
		dtlLocationRepo.delete(trndNo);
		dtlItemsrlRepo.delete(trndNo);
		dtlRepo.deleteById(trndNo);

		return true;
		// TRND_NO
	}

	@Transactional
	public Map processItemSrlStock(InTrndtl master) {
		Map result = dao.procItemSrlRangeStock(master);
		return result;

	}

	@Transactional
	public Map procGetStockQty(InTrndtl master) {
		Map result = dao.procGetStockQty(master);
		return result;

	}

}
