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
import com.pridesyserp.in.dao.IN1010Dao;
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
public class IN1010Service {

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
	IN1010Dao dao;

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
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
			modelService.bindAccessInfoWithNoWhenInsert(master);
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
			InTrndtl dtl = objectMapper.convertValue(dtlData, InTrndtl.class);

			dtl.ORIG_SQL_STATE = dtl.SQL_STATE;

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);

				dtl.TRN_DATE = master.TRN_DATE;
				dtl.CURR_BU = master.CURR_BU;
				Map result = dao.processTrnDtlPostInsert(dtl);
				dtl.OUT_MESSEGE = ParserUtils.getString(result, "P_OUT_MSG");

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRN_NO", dtl.TRN_NO);
				data.put("TRN_DATE", dtl.TRN_DATE);
				data.put("CURR_BU", dtl.CURR_BU);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}
			
			if (data.get("SRL_FLAG") !=null) {
				dtl.SRL_FLAG = Long.parseLong(data.get("SRL_FLAG").toString());
			}

			if (dtl.DTL_LIST_ITEM_SRL != null) {
				List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtl,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (dtl.DTL_LIST_LOCATION != null) {
				List<Map<String, Object>> locationDtlList = saveLocationDtls(dtl,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locationDtlList);

			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());

			}
			responseList.add(data);
		}

		return responseList;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master, InTrndtl dtlTrn,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

			dtlSrl.ORIG_SQL_STATE = dtlSrl.SQL_STATE;

			if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_INSERT || dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {

				dtlSrl.TRN_NO = master.TRN_NO;
				dtlSrl.CURR_BU = master.CURR_BU;
				dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;

				if (dtlTrn.SRL_FLAG == 3) {
					dao.processFabsrlDataDelete(dtlSrl);
					dtlSrl.V_SRL_NO = dtlSrl.P_NO;

				}
				if (dtlSrl.SERIAL_NO == null) {
					dtlSrl.MSG_ITM_SRL = "'Serial No cannot be blank!";
					return null;
				}

				if (dtlTrn.SRL_FLAG == 2) {
					dao.processFabsrlDataDelete(dtlSrl);

					dtlSrl.V_SRL_NO = dtlSrl.P_NO;

				}

				if (dtlSrl.BATCH_QTY == null) {
					dtlSrl.BATCH_QTY = 0.00;
				}

				if (dtlSrl.BATCH_QTY < 0.00) {

					dtlSrl.MSG_ITM_SRL = "Batch Qty cannot be blank/zero";
					return null;
				}

				if (data.get("V_SRL_NO") !=null) {
					dtlSrl.V_SRL_NO = Long.parseLong(data.get("V_SRL_NO").toString());
				}
				
				if (dtlSrl.V_SRL_NO != null && dtlSrl.V_SRL_NO < 0) {

					dtlSrl.MSG_ITM_SRL = "Negative stock found";
					return null;
				}

				if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
					dtlSrl.TRND_NO = dtlTrn.TRND_NO;
					dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);

					data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
					data.put("TRND_NO", dtlSrl.TRND_NO);
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

					responseList.add(data);

				} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {
					commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
					responseList.add(data);
				}
			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (master.TRNTYPE_NO != 186) {
					dtlSrl.CURR_BU = master.CURR_BU;
					dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
					dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
					dao.processFabsrlDataDelete(dtlSrl);
//					if (dtlSrl.BATCH_QTY <= 0) {

						dtlItemsrlRepo.deleteById(dtlSrl.pickNo());

//					}
				}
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
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, request, InItemsrl.class);
		return response;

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
	public Map processItemSrlStock(InTrn master) {
		Map result = dao.processItemSrlStock(master);
		return result;

	}

}
