/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1089Dao;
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
 *
 * @author LENOVO
 */
@Service
public class IN1089Service {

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
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("RCV_FLAG", master.RCV_FLAG);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveTrnDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);
		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveTrnDtls(InTrn master,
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
			InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

			dtlTrn.ORIG_SQL_STATE = dtlTrn.SQL_STATE;

			dtlTrn.TRN_NO = master.TRN_NO;
			modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
			dtlTrn.ORIG_SQL_STATE = dtlTrn.SQL_STATE;

			if (dtlTrn.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

				dtlTrn.TRN_NO = master.TRN_NO;
				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.FLAG = 2L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					dtlTrn = modelService.save(dtlRepo, dtlTrn);
				}

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("TRN_NO", dtlTrn.TRN_NO);
				data.put("TRN_DATE", dtlTrn.TRN_DATE);
				data.put("CURR_BU", dtlTrn.CURR_BU);
				data.put("FLAG", dtlTrn.FLAG);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if ((dtlTrn.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE)) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
			}

			if (dtlTrn.DTL_LIST_ITEM_SRL != null) {
				List<Map<String, Object>> srlDtlList = saveSrlDtls(dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (dtlTrn.DTL_LIST_LOCATION != null) {
				List<Map<String, Object>> locationDtlList = saveLocationDtls(dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locationDtlList);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlTrn.TRN_NO = master.TRN_NO;
				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.FLAG = 0L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					dtlLocationRepo.delete(dtlTrn.TRND_NO);
					dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
					dtlRepo.deleteById(dtlTrn.TRND_NO);
				}
			}

			if ((dtlTrn.ORIG_SQL_STATE == Model.SQL_STATE_DELETE)) {
				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.delete(dtlTrn);
			}
			responseList.add(data);
		}
		return responseList;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrndtl master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl dtl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.TRND_NO = master.TRND_NO;
				dtl = modelService.save(dtlItemsrlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRND_NO", dtl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (data.get("SRL_RANGE_FLAG") != null && Long.parseLong(data.get("SRL_RANGE_FLAG").toString()) == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStock(dtl.ISU_QTY, dtl.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrndtl master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation dtl = objectMapper.convertValue(dtlData, InLocation.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRND_NO = master.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlLocationRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRND_NO", dtl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.delete(dtl);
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
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, InItemsrl.class);
			InItemsrl dtl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlItemsrlRepo, dtl);

				data.put(commonService.getPkName(InItemsrl.class), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), InItemsrl.class, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (dtl.SRL_RANGE_FLAG == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStock(dtl.ISU_QTY, dtl.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public void deleteItemSrl(InItemsrl master) {
		if (master.SRL_RANGE_FLAG == 1L) {
			dtlItemsrlRepo.updateItemSrlRangeStock(master.ISU_QTY, master.ITEMSRL_NO);
		}
		dtlItemsrlRepo.deleteById(master.pickNo());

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
