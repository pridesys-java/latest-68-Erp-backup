package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1026Dao;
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
 * @author rajuan
 */
@Service
public class IN1026Service {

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
	IN1026Dao dao;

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
		if (request.get("DTL_LIST_ITEM_SRL") != null) {
			masterData.put("DTL_LIST_ITEM_SRL", modelService.getDtlList(request, "DTL_LIST_ITEM_SRL", InItemsrl.class));
		}
		if (request.get("DTL_LIST_LOCATION") != null) {
			masterData.put("DTL_LIST_LOCATION",
					modelService.getDtlList(request, "DTL_LIST_LOCATION", InLocation.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
			master.ISSUED_FLAG = 1L;
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("ISSUED_FLAG", master.ISSUED_FLAG);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = (List<Map<String, Object>>) request.get("DTL_LIST");
			List<Map<String, Object>> responseList = new ArrayList<>();

			for (Map<String, Object> data : dtlList) {
				Map<String, Object> dtlData = modelService.filterByEntity(data, InTrndtl.class);
				InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
					dtlTrn.TRN_NO = master.TRN_NO;
					dtlTrn.FLAG = 2L;
					modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
					dtlTrn = modelService.save(dtlRepo, dtlTrn);

					data.put(commonService.getPkName(InTrndtl.class), dtlTrn.pickNo());
					data.put("TRN_NO", master.TRN_NO);
					data.put("FLAG", dtlTrn.FLAG);
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				} else if ((dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE)) {

					Map result = dao.procDataDelete(dtlTrn);

					commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), InTrndtl.class, dtlData);
					dtlData.put("TRN_DATE", master.TRN_DATE);
					dtlData.put("FLAG", 1L);
					dtlData.put("P_NO", ParserUtils.getLong(result, "P_TRNDTL_NO"));
				}

				if (master.DTL_LIST_ITEM_SRL != null) {
					List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtlTrn,
							(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

					request.put("DTL_LIST_ITEM_SRL", srlDtlList);
				}

				if (master.DTL_LIST_LOCATION != null) {
					List<Map<String, Object>> locationDtlList = saveLocationDtls(master, dtlTrn,
							(List<Map<String, Object>>) request.get("DTL_LIST_LOCATION"), InLocation.class);

					request.put("DTL_LIST_LOCATION", locationDtlList);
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

				responseList.add(data);
			}

			request.put("DTL_LIST", responseList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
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
				dtlSrl.TRND_NO = dtlTrn.TRND_NO;
				dtlSrl.TRNTYPE_FLAG = "I";
				modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
				dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);

				data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
				data.put("TRND_NO", dtlSrl.TRND_NO);
				data.put("TRNTYPE_FLAG", dtlSrl.TRNTYPE_FLAG);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dtlData.put("TRN_NO", master.TRN_NO);
				dtlData.put("CURR_BU", master.CURR_BU);
				dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);

				if (dtlTrn.SRL_FLAG == 3) {
					if (dtlSrl.SERIAL_NO == null) {
						dtlSrl.MSG_ITM_SRL = "'Serial No cannot be blank!";
						return null;
					} else {
						commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
					}

				} else if (dtlTrn.SRL_FLAG == 2) {
					if (dtlSrl.BATCH_QTY == null) {
						dtlSrl.BATCH_QTY = 0.00;
						dtlData.put("BATCH_QTY", 0.00);
					}
					if (dtlSrl.BATCH_QTY < 0.00) {
						dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
						return null;
					} else {
						commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
					}

				}

				data.put("TRN_NO", master.TRN_NO);
				data.put("CURR_BU", master.CURR_BU);
				data.put("ITEM_NO", dtlTrn.ITEM_NO);

				responseList.add(data);
			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrn master, InTrndtl dtlTrn,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation dtlLoc = objectMapper.convertValue(dtlData, InLocation.class);

			if (dtlLoc.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlLoc.TRND_NO = dtlTrn.TRND_NO;
				dtlLoc.TRNTYPE_FLAG = "I";
				modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);
				dtlLocationRepo.save(dtlLoc);

				data.put(commonService.getPkName(entityClass), dtlLoc.pickNo());
				data.put("TRND_NO", dtlLoc.TRND_NO);
				data.put("TRNTYPE_FLAG", dtlLoc.TRNTYPE_FLAG);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);
				dtlData.put("CURR_BU", master.CURR_BU);
				dtlData.put("SOURCE_NO", dtlTrn.ITEM_NO);
				dtlData.put("TRN_DATE", master.TRN_DATE);
				dtlData.put("LOC_NO", dtlLoc.LOCATION_NO);
				dtlData.put("QTY", dtlLoc.LOC_QTY);

				commonService.updateBySqlQueryForDynamicJson(dtlLoc.pickTableName(), entityClass, dtlData);

				data.put("ITEM_NO", dtlTrn.ITEM_NO);
				data.put("CURR_BU", master.CURR_BU);
				data.put("SOURCE_NO", dtlTrn.ITEM_NO);
				data.put("TRN_DATE", master.TRN_DATE);
				data.put("LOC_NO", dtlLoc.LOCATION_NO);
				data.put("QTY", dtlLoc.LOC_QTY);

				responseList.add(data);
			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
				dtlLoc.CURR_BU = master.CURR_BU;
				dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
				dtlLoc.TRN_DATE = master.TRN_DATE;
				dtlLoc.TRN_NO = master.TRN_NO;
				dtlLoc.LOC_NO = dtlLoc.LOCATION_NO;
				dtlLoc.QTY = dtlLoc.LOC_QTY;

				dtlLoc.FLAG = 0L;

				dtlLocationRepo.deleteById(dtlLoc.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public void deleteMaster(InTrn master) {

		if (master.DTL_LIST != null) {

			for (InTrndtl dtlTrn : master.DTL_LIST) {

				dtlTrn.FLAG = 0L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					dtlLocationRepo.delete(dtlTrn.TRND_NO);
					dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
					dtlRepo.delete(dtlTrn.TRND_NO);
				}
			}

		}
		masterRepo.deleteById(master.TRN_NO);
	}

	@Transactional
	public void deleteItemSrl(InItemsrl master) {

		if (master.SRL_RANGE_FLAG == 1L) {
			dtlItemsrlRepo.updateItemSrlRangeStock(master.ISU_QTY, master.ITEMSRL_NO);
		}
		dtlItemsrlRepo.deleteById(master.pickNo());

	}

	@Transactional
	public List<InTrndtl> prSourceStockQtyChk(List<InTrndtl> masterList) {

		for (InTrndtl data : masterList) {

			dao.prSourceStockQtyChk(data);
		}
		return masterList;

	}

}
