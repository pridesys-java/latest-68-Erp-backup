package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1312Dao;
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
 * @author rajuanul
 */
@Service
public class IN1312Service {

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
	IN1312Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {
		String message = "Data not changed.";

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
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

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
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
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
				dtlTrn.TRN_NO = master.TRN_NO;
				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.FLAG = 1L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					dtlTrn = modelService.save(dtlRepo, dtlTrn);
				}

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("TRN_NO", dtlTrn.TRN_NO);
				data.put("TRN_DATE", dtlTrn.TRN_DATE);
				data.put("CURR_BU", dtlTrn.CURR_BU);
				data.put("FLAG", dtlTrn.FLAG);
				data.put("P_NO", dtlTrn.P_NO);
				data.put("message", dtlTrn.TRND_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);

				data.put("message", dtlTrn.TRND_NO + " updated successfully!");
				responseList.add(data);
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locDtlList = saveLocationDtls(master, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locDtlList);
			}

			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlTrn.TRN_NO = master.TRN_NO;
				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.FLAG = 1L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					dtlLocationRepo.delete(dtlTrn.TRND_NO);
					dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
					dtlRepo.deleteById(dtlTrn.TRND_NO);
				}
				data.put("message", dtlTrn.TRND_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master, InTrndtl trnDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl srlDtl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (srlDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				srlDtl.TRND_NO = srlDtl.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(srlDtl);
				srlDtl = modelService.save(dtlItemsrlRepo, srlDtl);

				data.put("message", srlDtl.ITEMSRL_NO + " inserted successfully!");
				data.put(commonService.getPkName(entityClass), srlDtl.pickNo());
				data.put("TRND_NO", srlDtl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				srlDtl.TRN_NO = master.TRN_NO;
				srlDtl.CURR_BU = master.CURR_BU;
				srlDtl.ITEM_NO = trnDtl.ITEM_NO;

				if (trnDtl.SRL_FLAG == 3) {
					if (srlDtl.SERIAL_NO == null) {
						srlDtl.MSG_ITM_SRL = "'Serial No cannot be blank!";
						dtlData.put("MSG_ITM_SRL", srlDtl.MSG_ITM_SRL);
						return null;
					}
					// EXECUTE QUERY8;
					dao.procFabSrl3DataDelete(srlDtl);
					if (srlDtl.P_NO >= 0) {
						commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), entityClass, dtlData);
					}

				} else if (trnDtl.SRL_FLAG == 2) {
					// //QUERY9
					dao.procfabSrl2DataDelete(srlDtl);
					if (srlDtl.BATCH_QTY == null) {
						srlDtl.BATCH_QTY = 0.00;
						dtlData.put("BATCH_QTY", srlDtl.BATCH_QTY);
					}
					if (srlDtl.BATCH_QTY < 0.00) {
						srlDtl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
						dtlData.put("MSG_ITM_SRL", srlDtl.MSG_ITM_SRL);
						return null;
					}
					if (srlDtl.P_NO >= 0) {
						commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), entityClass, dtlData);
					}

				}

				data.put("message", srlDtl.ITEMSRL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (srlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (trnDtl.SRL_FLAG == 3) {
					srlDtl.CURR_BU = master.CURR_BU;
					srlDtl.ITEM_NO = trnDtl.ITEM_NO;
					srlDtl.SO_DTL_NO = trnDtl.SO_DTL_NO;
					// EXECUTE QUERY 1o
					dao.procFabSrl3DataDelete(srlDtl);
					if (srlDtl.P_NO >= 0) {
						dtlItemsrlRepo.deleteById(srlDtl.pickNo());
					}
				} else if (trnDtl.SRL_FLAG == 2) {
					srlDtl.CURR_BU = master.CURR_BU;
					srlDtl.ITEM_NO = trnDtl.ITEM_NO;
					srlDtl.SO_DTL_NO = trnDtl.SO_DTL_NO;
					// EXECUTE QUERY 11
					dao.procfabSrl2DataDelete_11(srlDtl);
					if (srlDtl.P_NO >= 0) {
						dtlItemsrlRepo.deleteById(srlDtl.pickNo());
					}
				}
				data.put("message", srlDtl.ITEMSRL_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrn master, InTrndtl trnDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation locDtl = objectMapper.convertValue(dtlData, InLocation.class);

			if (locDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				locDtl.TRND_NO = locDtl.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(locDtl);

				locDtl = modelService.save(dtlLocationRepo, locDtl);

				data.put("message", locDtl.LOCLATIONDTL_NO + " inserted successfully!");
				data.put(commonService.getPkName(entityClass), locDtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (locDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				locDtl.ITEM_NO = trnDtl.ITEM_NO;
				locDtl.CURR_BU = master.CURR_BU;
				locDtl.SOURCE_NO = trnDtl.ITEM_NO;
				locDtl.TRN_DATE = master.TRN_DATE;
				locDtl.TRN_NO = master.TRN_NO;
				locDtl.LOC_NO = locDtl.LOCATION_NO;
				locDtl.QTY = locDtl.LOC_QTY;
				locDtl.FLAG = 1L;
				// EXECUTE QUERY 6
				dao.processLocSrlDat0Delete(locDtl);
				if (locDtl.P_NO >= 0) {
					dtlData.put("ITEM_NO", locDtl.ITEM_NO);
					dtlData.put("CURR_BU", master.CURR_BU);
					commonService.updateBySqlQueryForDynamicJson(locDtl.pickTableName(), entityClass, dtlData);
				}

				data.put("message", locDtl.LOCLATIONDTL_NO + " updated successfully!");
				data.put("ITEM_NO", trnDtl.ITEM_NO);
				data.put("CURR_BU", master.CURR_BU);
				data.put("SOURCE_NO", trnDtl.ITEM_NO);
				data.put("TRN_DATE", master.TRN_DATE);
				data.put("TRN_NO", master.TRN_NO);
				data.put("LOC_NO", locDtl.LOCATION_NO);
				data.put("QTY", locDtl.LOC_QTY);
				data.put("FLAG", 1L);

				responseList.add(data);
			}

			if (locDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				locDtl.ITEM_NO = trnDtl.ITEM_NO;
				locDtl.CURR_BU = master.CURR_BU;
				locDtl.SOURCE_NO = trnDtl.ITEM_NO;
				locDtl.TRN_DATE = master.TRN_DATE;
				locDtl.TRN_NO = master.TRN_NO;
				locDtl.LOC_NO = locDtl.LOCATION_NO;
				locDtl.QTY = locDtl.LOC_QTY;

				locDtl.FLAG = 0L;

				// EXECUTE QUERY 7
				dao.processLocSrlDat0Delete(locDtl);
				if (locDtl.P_NO >= 0) {
					dtlLocationRepo.deleteById(locDtl.pickNo());
				}
				data.put("message", locDtl.LOCLATIONDTL_NO + " deleted successfully!");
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

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : masterList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, InItemsrl.class);
			InItemsrl srlDtl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (srlDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(srlDtl);
				srlDtl = modelService.save(dtlItemsrlRepo, srlDtl);

				data.put("message", srlDtl.ITEMSRL_NO + " inserted successfully!");
				data.put(commonService.getPkName(InItemsrl.class), srlDtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), InItemsrl.class, dtlData);
				data.put("message", srlDtl.ITEMSRL_NO + " updated successfully!");
				responseList.add(data);
			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (srlDtl.SRL_RANGE_FLAG == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStock(srlDtl.ISU_QTY, srlDtl.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(srlDtl.pickNo());
				data.put("message", srlDtl.ITEMSRL_NO + " deleted successfully!");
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
	public Map procDeleteeChk3(InItemsrl master) {
		Map result = dao.procFabSrl3DataDeleteChk(master);
		return result;

	}

	@Transactional
	public Map procDeleteeChk2(InItemsrl master) {
		Map result = dao.procfabSrl2DataDelete2(master);
		return result;

	}

	@Transactional
	public Map processDefaultLocQtySave(Map<String, Object> data) {
		Map result = dao.processDefaultLocQtySave(data);
		return result;
	}

}
