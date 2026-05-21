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
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1100Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InPrProdwastagecause;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InTrndtlwastage;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InPrProdwastagecauseRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlwastageRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IN1100Service {
	private final InTrnRepo masterRepo;
	private final InTrndtlRepo dtlRepo;
	private final InLocationRepo dtlLocationRepo;
	private final InItemsrlRepo dtlItemsrlRepo;
	private final ModelService modelService;
	private final IN1100Dao dao;
	private final KeyDao keyDao;
	private final CommonService commonService;
	private final InTrndtlwastageRepo trndtlwastageRepo;
	private final InPrProdwastagecauseRepo prodwastagecause;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = (List<Map<String, Object>>) request.get("DTL_LIST");
			List<Map<String, Object>> responseList = new ArrayList<>();

			for (Map<String, Object> data : dtlList) {
				Map<String, Object> dtlData = modelService.filterByEntity(data, InTrndtl.class);

				InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
					dtlTrn.TRN_NO = master.TRN_NO;
					dtlTrn.TRN_DATE = master.TRN_DATE;
					dtlTrn.CURR_BU = master.CURR_BU;
					dtlTrn.FLAG = 2L;
					Map result = dao.procDataDelete(dtlTrn);
					dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");
					modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
					if (dtlTrn.P_NO >= 0) {
						dtlTrn = modelService.save(dtlRepo, dtlTrn);
						dao.postInsert(dtlTrn);
					}

					data.put("TRN_NO", dtlTrn.TRN_NO);
					data.put("TRN_DATE", dtlTrn.TRN_DATE);
					data.put("CURR_BU", dtlTrn.CURR_BU);
					data.put("FLAG", dtlTrn.FLAG);
					data.put("P_NO", dtlTrn.P_NO);
					data.put(commonService.getPkName(InTrndtl.class), dtlTrn.pickNo());
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				} else if ((dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE)) {

					Map result = dao.procDataDelete(dtlTrn);
					dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");
					dtlData.put("TRN_NO", master.TRN_NO);

					commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), InTrndtl.class, dtlData);

					data.put("TRN_NO", master.TRN_NO);
					data.put("P_NO", dtlTrn.P_NO);

				}

				if (request.get("DTL_LIST_ITEM_SRL") != null) {
					List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtlTrn,
							(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

					request.put("DTL_LIST_ITEM_SRL", srlDtlList);
				}

				if (request.get("DTL_LIST_LOCATION") != null) {
					List<Map<String, Object>> locationDtlList = modelService.saveDtl(dtlLocationRepo, dtlTrn,
							(List<Map<String, Object>>) request.get("DTL_LIST_LOCATION"), InLocation.class);

					request.put("DTL_LIST_LOCATION", locationDtlList);
				}

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
					dtlLocationRepo.delete(dtlTrn.TRND_NO);
					dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
					dtlRepo.deleteById(dtlTrn.TRND_NO);
				}

				responseList.add(data);
			}

			request.put("DTL_LIST", responseList);
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master, InTrndtl dtlTrn,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
				dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);

				data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
				data.put("TRND_NO", dtlTrn.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (dtlSrl.SRL_RANGE_FLAG != null && dtlSrl.SRL_RANGE_FLAG == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStock(dtlSrl.ISU_QTY, dtlSrl.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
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
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> requestList) {

		List<Map<String, Object>> responseList = new ArrayList<>();

		for (Map<String, Object> masterMap : requestList) {
			Map<String, Object> masterData = modelService.filterByEntity(masterMap, InItemsrl.class);
			ObjectMapper objectMapper = new ObjectMapper();
			InItemsrl master = objectMapper.convertValue(masterData, InItemsrl.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				master = modelService.save(dtlItemsrlRepo, master);

				masterMap.put(commonService.getPkName(InItemsrl.class), master.pickNo());
				masterMap.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItemsrl.class, masterMap);
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (master.SRL_RANGE_FLAG == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStock(master.ISU_QTY, master.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(master.pickNo());
			}

			responseList.add(masterData);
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
	public Map procGetStockQty(InTrndtl master) {
		Map result = dao.procGetStockQty(master);
		return result;

	}

	public Object saveTrndtlWastage(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(trndtlwastageRepo, dataList, InTrndtlwastage.class);
		return response;
	}

	public Object saveProdWastageCause(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(prodwastagecause, dataList,
				InPrProdwastagecause.class);
		return response;
	}

}
