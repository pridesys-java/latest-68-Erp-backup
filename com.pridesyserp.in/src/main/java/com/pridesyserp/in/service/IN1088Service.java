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
import com.pridesyserp.in.dao.IN1088Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;

import java.util.ArrayList;
import java.util.Date;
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
public class IN1088Service {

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
	IN1088Dao dao;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	// @Transactional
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
			master.RCV_FLAG = 1L;
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);
			request.put("RCV_FLAG", master.RCV_FLAG);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveDtls(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE)

		{
			masterRepo.deleteById(master.pickNo());
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(Map<String, Object> request,
			InTrn master, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {

			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);
			dtlTrn.ORIG_SQL_STATE = dtlTrn.SQL_STATE;

			if (dtlTrn.SQL_STATE != 0L) {

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
					dtlTrn.TRN_NO = master.TRN_NO;
					modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
					dtlTrn = modelService.save(dtlRepo, dtlTrn);
					dao.procPostInsertTrnDtl(dtlTrn);

					data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
					data.put("TRN_NO", master.TRN_NO);
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

					responseList.add(data);

				} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
					dtlData.put("TRN_NO", master.TRN_NO);

					Map result = dao.procDataDelete(dtlTrn);
					dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

					if (dtlTrn.P_NO == null) {
						dtlTrn.P_NO = 0L;
						data.put("P_NO", dtlTrn.P_NO);
					}

					if (dtlTrn.P_NO >= 0) {
						commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
						if (dtlTrn.TRNTYPE_NO != null) {
							if (dtlTrn.TRNTYPE_NO == 303) {
								dao.procPostUpdateTrnDtl(dtlTrn);
							}
						}
					}

					data.put("P_NO", dtlTrn.P_NO);
					data.put("TRN_NO", master.TRN_NO);
					data.put("TRN_DATE", master.TRN_DATE);
					data.put("CURR_BU", master.CURR_BU);
					data.put("FLAG", 1L);

					responseList.add(data);
				}

				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;

				if (request.get("DTL_LIST_ITEM_SRL") != null) {
					List<Map<String, Object>> srlDtlList = saveSrlDtls(data, dtlTrn,
							(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

					request.put("DTL_LIST_ITEM_SRL", srlDtlList);
				}

				if (request.get("DTL_LIST_LOCATION") != null) {
					List<Map<String, Object>> locDtlList = saveLocDtls(data, dtlTrn,
							(List<Map<String, Object>>) request.get("DTL_LIST_LOCATION"), InLocation.class);

					request.put("DTL_LIST_LOCATION", locDtlList);
				}

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
					dtlTrn.TRN_NO = master.TRN_NO;
					dtlTrn.TRN_DATE = master.TRN_DATE;
					dtlTrn.CURR_BU = master.CURR_BU;
					dtlTrn.FLAG = 0L;
					Map result = dao.procDataDelete(dtlTrn);
					dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

					if (dtlTrn.P_NO >= 0) {
						dao.delete(dtlTrn.TRND_NO);
						dao.deleteSrl(dtlTrn.TRND_NO);
						dtlRepo.deleteById(dtlTrn.TRND_NO);
					}
				}
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(Map<String, Object> trnDtlRequest,
			InTrndtl dtlTrn, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlSrl.TRND_NO = dtlTrn.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
				dtlSrl.ORIG_SQL_STATE = dtlSrl.SQL_STATE;
				try {
					dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
				} catch (Exception e) {
					e.printStackTrace();
				}
				dao.procPostInsertItemSrl(dtlSrl);

				data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
				data.put("TRND_NO", dtlSrl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dtlData.put("CURR_BU", Long.parseLong(data.get("CURR_BU").toString()));
				dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);

				if (Long.parseLong(trnDtlRequest.get("SRL_FLAG").toString()) == 3) {
					if (trnDtlRequest.get("SERIAL_NO").toString() == null) {
						dtlSrl.MSG_ITM_SRL = "'Serial No cannot be blank!";
						return null;
					}
					dao.procFabSrl3DataDelete(dtlSrl);
					if (Long.parseLong(trnDtlRequest.get("P_NO").toString()) >= 0) {
						commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
					}

				} else if (Long.parseLong(trnDtlRequest.get("SRL_FLAG").toString()) == 2) {
					dao.procfabSrl2DataDelete(dtlSrl);
					if (dtlSrl.BATCH_QTY == null) {
						dtlData.put("BATCH_QTY", 0.00);
					}
					if (dtlSrl.BATCH_QTY < 0.00) {
						dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
						return null;
					}
					if (Long.parseLong(trnDtlRequest.get("P_NO").toString()) >= 0) {
						commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
						if (trnDtlRequest.get("TRNTYPE_NO") != null
								&& Long.parseLong(trnDtlRequest.get("TRNTYPE_NO").toString()) == 303) {
							dao.procPostUpdateTrnDtl(dtlTrn);
						}
					}

				}

				data.put("CURR_BU", Long.parseLong(data.get("CURR_BU").toString()));
				data.put("ITEM_NO", dtlTrn.ITEM_NO);
				data.put("BATCH_QTY", 0.00);

				responseList.add(data);
			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlSrl.CURR_BU = dtlTrn.CURR_BU;
				if (Long.parseLong(trnDtlRequest.get("SRL_FLAG").toString()) == 3) {
					dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
					dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
					dao.procFabSrl3DataDelete(dtlSrl);
					if (dtlSrl.P_NO >= 0) {
						dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
					}
				} else if (Long.parseLong(trnDtlRequest.get("SRL_FLAG").toString()) == 2) {
					dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
					//dtlSrl.SO_DTL_NO = Long.parseLong(trnDtlRequest.get("SO_DTL_NO").toString());
					// EXECUTE QUERY 11
					dao.procfabSrl2DataDelete_11(dtlSrl);
					if (dtlSrl.P_NO >= 0) {
						dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
					}
				}
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocDtls(Map<String, Object> trnDtlRequest,
			InTrndtl dtlTrn, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation dtlLoc = objectMapper.convertValue(dtlData, InLocation.class);

			if (dtlLoc.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlLoc.TRND_NO = dtlTrn.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);
				dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

				data.put(commonService.getPkName(entityClass), dtlLoc.pickNo());
				data.put("TRND_NO", dtlTrn.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				responseList.add(data);
			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);

				dao.processLocSrlDat0Delete(dtlLoc);
				if (dtlTrn.P_NO >= 0) {
					commonService.updateBySqlQueryForDynamicJson(dtlLoc.pickTableName(), entityClass, dtlData);
				}

				data.put("ITEM_NO", dtlTrn.ITEM_NO);
				data.put("CURR_BU", Long.parseLong(trnDtlRequest.get("CURR_BU").toString()));
				data.put("SOURCE_NO", dtlTrn.ITEM_NO);
				data.put("TRN_DATE", dtlTrn.TRN_DATE);
				data.put("FLAG", 0L);
				data.put("ITEM_NO", dtlTrn.ITEM_NO);

				responseList.add(data);
			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
				dtlLoc.CURR_BU = dtlTrn.CURR_BU;
				dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
				dtlLoc.TRN_DATE = dtlTrn.TRN_DATE;
				dtlLoc.FLAG = 1L;
				// EXECUTE QUERY 7
				dao.processLocSrlDat0Delete(dtlLoc);
				if (dtlLoc.P_NO >= 0) {
					dtlLocationRepo.deleteById(dtlLoc.pickNo());
				}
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
	public Map processSrlDataDelet(InLocation master) {
		Map result = dao.processLocSrlDat0Delete(master);
		return result;

	}

	@Transactional
	public boolean deleteItemSrl(Long trndNo, Long itemNo) {
		dtlItemsrlRepo.deleteByTrndNoItemNo(trndNo, itemNo);
		return true;
	}

	public List<InTrndtl> procGetStockQty(List<InTrndtl> masterList) {
		for (InTrndtl data : masterList) {

			dao.procGetStockQty(data);
		}
		return masterList;

	}

	@Transactional
	public InItemsrl clearData(InItemsrl master) {

		if (master.SRL_FLAG == 3) {

			dao.procfabSrl3DataDelete(master);

		} else if (master.SRL_FLAG == 2) {
			dao.procfabSrl2DataDelete(master);
		}

		return master;
	}

}
