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
import com.pridesyserp.in.dao.IN1111Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
public class IN1111Service {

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
	IN1111Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse save(Map<String, Object> request) {
		String message = "Data not changed.";

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
			dao.inTrnPreInsert(request);
			master = modelService.save(masterRepo, master);

			message = master.TRN_NO + " inserted successfully!";
			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
			message = master.TRN_NO + " updated successfully!";
		}

		DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String keyDate = formatter.format(master.TRN_DATE);
		master.TRN_LIST = master.TRN_ID + " " + "(" + keyDate + ")";

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			dao.inTrnPreDelete(master);
			masterRepo.deleteById(master.pickNo());
			message = master.TRN_NO + " deleted successfully!";
		}
		return AppResponse.build(HttpStatus.OK).body(request).message(message);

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
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

				dao.inTrndtlPreInsert(master, dtlData);
				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("message", dtlTrn.TRND_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.inTrndtlPreUpdate(master, dtlData);
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
				data.put("message", dtlTrn.TRND_NO + " updated successfully!");
				responseList.add(data);
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locDtlList = modelService.saveDtl(dtlLocationRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locDtlList);
			}

			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlItemsrlRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.inTrndtlPreDelete(master, dtlData);
				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
				data.put("message", dtlTrn.TRND_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrndtl trnDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl srlDtl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (srlDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				srlDtl.TRND_NO = trnDtl.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(srlDtl);

				srlDtl = modelService.save(dtlItemsrlRepo, srlDtl);

				data.put("message", srlDtl.ITEMSRL_NO + " inserted successfully!");
				data.put(commonService.getPkName(entityClass), srlDtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), entityClass, dtlData);
				data.put("message", srlDtl.ITEMSRL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (srlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.inItemSrlPreDelete(dtlData, dtlData);
				dtlItemsrlRepo.delete(srlDtl.TRND_NO);
				data.put("message", srlDtl.ITEMSRL_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrndtl trnDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation locDtl = objectMapper.convertValue(dtlData, InLocation.class);

			if (locDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				locDtl.TRND_NO = trnDtl.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(locDtl);

				locDtl = modelService.save(dtlLocationRepo, locDtl);

				data.put("message", locDtl.LOCLATIONDTL_NO + " inserted successfully!");
				data.put(commonService.getPkName(entityClass), locDtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (locDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(locDtl.pickTableName(), entityClass, dtlData);
				data.put("message", locDtl.LOCLATIONDTL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (locDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.inLocationPreDelete(dtlData, data);
				dtlLocationRepo.delete(locDtl.TRND_NO);
				data.put("message", locDtl.LOCLATIONDTL_NO + " deleted successfully!");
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
	public <M extends Model, N extends Model> List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, InItemsrl.class);
			InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
				modelService.save(dtlItemsrlRepo, dtlSrl);

				data.put(commonService.getPkName(InItemsrl.class), dtlSrl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), InItemsrl.class, dtlData);
				responseList.add(data);
			}

			if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (dtlSrl.SRL_RANGE_FLAG == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStockIn1011(dtlSrl.ISU_START_NO, dtlSrl.ISU_END_NO, dtlSrl.ISU_QTY,
							dtlSrl.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
			}
		}

		return responseList;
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
