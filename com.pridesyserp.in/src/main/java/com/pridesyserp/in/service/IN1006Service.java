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
import com.pridesyserp.in.dao.IN1006Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemRepo;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1006Service {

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
	InItemRepo itemRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	IN1006Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);
		InTrn secondMaster = objectMapper.convertValue(masterData, InTrn.class);
		Long trnNo = null;

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			/* save for Issue */
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master.ISSUED_FLAG = 2L;
			master.REF_COMPANY_NO = auth.getCompanyNo();
			master.SS_CREATOR = auth.getUserNo();
			master.SS_OG_NO = auth.getCompanyNo();
			master.COMPANY_NO = auth.getCompanyNo();
			master.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault())
					.format(new java.util.Date());
			master.TRN_ID = "TRN" + masterRepo.generateReceiveId();

			master = modelService.save(masterRepo, master);
			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);

			/* Again save for Receive */
			secondMaster = modelService.bindAccessInfoWithNoWhenInsert(secondMaster);

			secondMaster.REF_TRN_NO = master.TRN_NO;
			secondMaster.CURR_BU = master.TRN_BU;
			secondMaster.TRN_BU = master.CURR_BU;
			secondMaster.RCV_FLAG = 2L;
			secondMaster.SS_CREATOR = auth.getUserNo();
			secondMaster.SS_OG_NO = auth.getCompanyNo();
			secondMaster.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault())
					.format(new java.util.Date());
			secondMaster.TRN_ID = "TRNR" + masterRepo.generateReceiveId();
			secondMaster = modelService.save(masterRepo, secondMaster);

			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);

			/* Again update receive trn */
			trnNo = masterRepo.getTrnNoByRefTrnNo(master.TRN_NO);
			String TrnId = masterRepo.getTrnIdByRefTrnNo(trnNo);
			masterData.put("REF_TRN_NO", master.TRN_NO);
			masterData.put("TRN_NO", trnNo);
			masterData.put("TRN_ID", TrnId);

			masterData.put("CURR_BU", master.TRN_BU);
			masterData.put("TRN_BU", master.CURR_BU);
			masterData.put("RCV_FLAG", 2L);
			masterData.put("SS_OG_NO", auth.getCompanyNo());
			masterData.put("SS_MODIFIER", auth.getUserNo());
			masterData.put("SS_MODIFIED_ON",
					new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date()));

			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveInTrnDtl(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtl.class, trnNo);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			/* Delete receive trn first */
			trnNo = masterRepo.getTrnNoByRefTrnNo(master.TRN_NO);
			dtlItemsrlRepo.deleteItemSrlByTrnNo(trnNo);
			dtlLocationRepo.deleteLocationByTrnNo(trnNo);
			dtlRepo.deleteIntrndtlByTrnNo(trnNo);
			masterRepo.deleteById(trnNo);

			/* Delete issue trn second */
			dtlItemsrlRepo.deleteItemSrlByTrnNo(master.TRN_NO);
			dtlLocationRepo.deleteLocationByTrnNo(master.TRN_NO);
			dtlRepo.deleteIntrndtlByTrnNo(master.TRN_NO);
			masterRepo.deleteById(master.TRN_NO);
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInTrnDtl(Map<String, Object> request,
			InTrn master, List<Map<String, Object>> dtlList, Class<N> entityClass, Long trnNo) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtl = objectMapper.convertValue(dtlData, InTrndtl.class);
			InTrndtl secondDtl = objectMapper.convertValue(dtlData, InTrndtl.class);
			Long trndNo = null;

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {

				Long refTrnNo = masterRepo.getTrnNoByRefTrnNo(master.TRN_NO);
				if (refTrnNo != null) {

					Long pNo = dao.checkItemStockBalace(master, dtl);
					if (pNo < 0L) {
						throw new IllegalArgumentException(
								"Now Item Stock is currently unavailable.So System will not support any issue transaction on the Item: "
										+ data.get("item_name"));
					}

					/* save for Issue */
					dtl = modelService.bindAccessInfoWithNoWhenInsert(dtl);
					dtl.TRN_NO = master.TRN_NO;
					dtl.TRN_DATE = master.TRN_DATE;
					dtl.CURR_BU = master.CURR_BU;

					dtl = modelService.save(dtlRepo, dtl);
					data.put("TRN_NO", master.TRN_NO);
					data.put("TRND_NO", dtl.TRND_NO);

					/* Again save for Receive */
					secondDtl.TRND_NO = null;
					secondDtl = modelService.bindAccessInfoWithNoWhenInsert(secondDtl);
					secondDtl.REF_TRND_NO = dtl.TRND_NO;
					secondDtl.RCV_QTY = secondDtl.ISU_QTY;
					secondDtl.TRN_NO = refTrnNo;
					secondDtl.TRN_DATE = master.TRN_DATE;
					secondDtl.CURR_BU = master.TRN_BU;
					secondDtl.ISU_QTY = null;

					secondDtl = modelService.save(dtlRepo, secondDtl);

					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				}

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Long pNo = dao.checkItemStockBalace(master, dtl);
				if (pNo < 0L) {
					throw new IllegalArgumentException(
							"Now Item Stock is currently unavailable.So System will not support any issue transaction on the Item: "
									+ data.get("item_name"));
				}

				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				/* Again update receive trn dtl */
				trnNo = masterRepo.getTrnNoByRefTrnNo(master.TRN_NO);
				trndNo = dtlRepo.getTrndNoByRefTrndNo(dtl.TRND_NO);

				dtlData.put("TRN_NO", trnNo);
				dtlData.put("TRND_NO", trndNo);
				dtlData.put("REF_TRND_NO", dtl.TRND_NO);
				dtlData.put("RCV_QTY", data.get("ISU_QTY"));
				dtlData.put("ISU_QTY", null);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (request.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtl,
						(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				request.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}
			if (request.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locationDtlList = saveLocDtls(master, dtl,
						(List<Map<String, Object>>) request.get("DTL_LIST_LOCATION"), InLocation.class);

				request.put("DTL_LIST_LOCATION", locationDtlList);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {

				/* Delete receive trn dtl first */
				trndNo = dtlRepo.getTrndNoByRefTrndNo(dtl.TRND_NO);
				dtlItemsrlRepo.deleteItemSrlChilds(trndNo);
				dtlLocationRepo.deleteLocationChilds(trndNo);
				dtlRepo.deleteById(trndNo);

				/* Delete issue trn dtl second */
				dtlItemsrlRepo.deleteItemSrlChilds(dtl.TRND_NO);
				dtlLocationRepo.deleteLocationChilds(dtl.TRND_NO);
				dtlRepo.deleteById(dtl.TRND_NO);
			}

			responseList.add(data);
		}
		return responseList;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master, InTrndtl trndtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> srlDtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl srlDtl = objectMapper.convertValue(srlDtlData, InItemsrl.class);

			InItemsrl secondSrlDtl = objectMapper.convertValue(srlDtlData, InItemsrl.class);

			if (srlDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				Long trndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);

				Long refTrndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				if (refTrndNo != null) {

					/* save issue */
					srlDtl = modelService.bindAccessInfoWithNoWhenInsert(srlDtl);
					srlDtl.TRNTYPE_FLAG = "I";
					srlDtl.TRND_NO = trndtl.TRND_NO;
					srlDtl = modelService.save(dtlItemsrlRepo, srlDtl);

					/* again save for receive */
					secondSrlDtl.ITEMSRL_NO = null;
					secondSrlDtl.REF_ITEMSRL_NO = srlDtl.ITEMSRL_NO;
					secondSrlDtl.CURR_BU = master.TRN_BU;
					secondSrlDtl = modelService.bindAccessInfoWithNoWhenInsert(secondSrlDtl);
					secondSrlDtl.TRNTYPE_FLAG = "R";
					secondSrlDtl.TRND_NO = refTrndNo;
					secondSrlDtl = modelService.save(dtlItemsrlRepo, secondSrlDtl);

					data.put("TRND_NO", srlDtl.TRND_NO);
					data.put("TRN_TYPE", srlDtl.TRN_TYPE);
					data.put("ITEMSRL_NO", srlDtl.ITEMSRL_NO);
					data.put("TRNTYPE_FLAG", srlDtl.TRNTYPE_FLAG);
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				}

				responseList.add(data);

			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Long trndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), entityClass, srlDtlData);

				/* Again update receive */
				Long refSrlNo = dtlItemsrlRepo.getSrlNoByRefTrndNo(trndNo);

				srlDtlData.put("TRND_NO", trndNo);
				srlDtlData.put("REF_ITEMSRL_NO", srlDtl.ITEMSRL_NO);
				srlDtlData.put("ITEMSRL_NO", refSrlNo);
				srlDtlData.put("TRNTYPE_FLAG", "R");

				commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), entityClass, srlDtlData);

				responseList.add(data);
			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				
				Long trndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				/* delete receive */
				dtlItemsrlRepo.deleteItemSrl(trndNo, srlDtl.ITEM_NO);

				dtlItemsrlRepo.deleteById(srlDtl.ITEMSRL_NO);
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocDtls(InTrn master, InTrndtl trndtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> locDtlData = modelService.filterByEntity(data, entityClass);
			InLocation locDtl = objectMapper.convertValue(locDtlData, InLocation.class);

			if (locDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				Long trndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				Long refTrndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				if (refTrndNo != null) {

					/* save for Issue */
					locDtl = modelService.bindAccessInfoWithNoWhenInsert(locDtl);
					locDtl.TRND_NO = trndtl.TRND_NO;
					locDtl.TRNTYPE_FLAG = "I";
					locDtl = modelService.save(dtlLocationRepo, locDtl);

					/* Again save for Receive */
					InLocation secondLocDtl = objectMapper.convertValue(locDtlData, InLocation.class);

					secondLocDtl.LOCLATIONDTL_NO = null;
					secondLocDtl = modelService.bindAccessInfoWithNoWhenInsert(secondLocDtl);
					secondLocDtl.TRND_NO = refTrndNo;
					secondLocDtl.TRNTYPE_FLAG = "R";
					secondLocDtl = modelService.save(dtlLocationRepo, secondLocDtl);

					data.put("TRND_NO", locDtl.TRND_NO);
					data.put("LOCLATIONDTL_NO", locDtl.LOCLATIONDTL_NO);
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				}

				responseList.add(data);

			} else if (locDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Long trndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				commonService.updateBySqlQueryForDynamicJson(locDtl.pickTableName(), entityClass, locDtlData);

				/* Again update receive trn dtl */
				Long locNo = dtlLocationRepo.getLocNoByRefTrnNo(trndNo);

				locDtlData.put("REF_LOCLATIONDTL_NO", locDtl.LOCLATIONDTL_NO);
				locDtlData.put("TRND_NO", trndNo);
				locDtlData.put("LOCLATIONDTL_NO", locNo);
				locDtlData.put("TRNTYPE_FLAG", "R");

				commonService.updateBySqlQueryForDynamicJson(locDtl.pickTableName(), entityClass, locDtlData);

				responseList.add(data);
			} else if (locDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				Long trndNo = dtlRepo.getTrndNoByRefTrndNo(trndtl.TRND_NO);
				dtlLocationRepo.deleteLocationByTrndNo(trndNo, locDtl.ITEM_NO, locDtl.LOCATION_NO);

				dtlLocationRepo.deleteById(locDtl.LOCLATIONDTL_NO);
			}
		}

		return responseList;
	}

	@Transactional
	public List<InLocation> saveLocation(List<InLocation> masterList) {

		return modelService.saveDtls(dtlLocationRepo, masterList);

	}

	@Transactional
	public List<InItemsrl> saveItemSrl(List<InItemsrl> masterList) {

		for (InItemsrl dtl : masterList) {
			dtl.ORIG_SQL_STATE = dtl.SQL_STATE;

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {

				dtlItemsrlRepo.deleteByTrnNoItemNoTrnType(dtl.TRND_NO, dtl.ITEM_NO, dtl.BATCH_NO, dtl.SERIAL_NO,
						dtl.CURR_BU);

				dtlItemsrlRepo.deleteById(dtl.pickNo());
			} else if (dtl.SQL_STATE == Model.SQL_STATE_INSERT || dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlItemsrlRepo, dtl);
				dao.saveItemsrl(dtl);

			}

			else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlItemsrlRepo.deleteByTrnNoItemNoTrnType(dtl.TRNDTL_NO, dtl.ITEM_NO, dtl.BATCH_NO, dtl.SERIAL_NO,
						dtl.TRN_BU);

				dao.saveItemsrl(dtl);

			}
		}

		return masterList;

	}

	@Transactional
	public boolean clearAll(Long trnDtlNo, Long itemNo, String batchNo, String serialNo, Long trnBu) {
		dtlItemsrlRepo.deleteByTrnNoItemNoTrnType(trnDtlNo, itemNo, batchNo, serialNo, trnBu);
		dtlItemsrlRepo.deleteByTrnNoItemNoTrnType(trnDtlNo, itemNo, batchNo, serialNo, trnBu);

		return true;
		// TRN_NO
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

		Long refTrnNo = masterRepo.getTrnNoByRefTrnNo(trnNo);
		if (refTrnNo != null) {
			deleteByTrnNo(refTrnNo);
		}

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
	public Map procGetStockQty(InTrndtl data) {

		Map result = dao.procGetStockQty(data);
		return result;

	}

}
