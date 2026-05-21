package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1286Dao;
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
 * @author rajuanul
 */
@Service
public class IN1286Service {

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
	IN1286Dao dao;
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
			master.ISSUED_FLAG = 1L;
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);
			request.put("ISSUED_FLAG", master.ISSUED_FLAG);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String keyDate = formatter.format(master.TRN_DATE);
		master.TRN_LIST = master.TRN_ID + " " + "(" + keyDate + ")";
		request.put("TRN_LIST", master.TRN_LIST);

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
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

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
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("TRN_NO", dtlTrn.TRN_NO);
				data.put("SQL_STATE", dtlTrn.TRN_DATE);
				data.put("CURR_BU", dtlTrn.CURR_BU);
				data.put("FLAG", dtlTrn.FLAG);
				data.put("P_NO", dtlTrn.P_NO);
				data.put("message", dtlTrn.TRND_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtlTrn.TRN_NO = master.TRN_NO;
				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.FLAG = 1L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO >= 0) {
					commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
				}

				data.put("TRN_NO", dtlTrn.TRN_NO);
				data.put("SQL_STATE", dtlTrn.TRN_DATE);
				data.put("CURR_BU", dtlTrn.CURR_BU);
				data.put("FLAG", dtlTrn.FLAG);
				data.put("P_NO", dtlTrn.P_NO);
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
				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
				data.put("message", dtlTrn.TRND_NO + " deleted successfully!");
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

				data.put(commonService.getPkName(InItemsrl.class), srlDtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("message", srlDtl.ITEMSRL_NO + " inserted successfully!");

				responseList.add(data);

			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), InItemsrl.class, dtlData);
				data.put("message", srlDtl.ITEMSRL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (srlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (srlDtl.SRL_RANGE_FLAG == 1L) {
					dtlItemsrlRepo.updateItemSrlRangeStock(srlDtl.ISU_QTY, srlDtl.ITEMSRL_NO);
				}
				dtlItemsrlRepo.deleteById(srlDtl.pickNo());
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
	public List<InTrndtl> procGetStockQty(List<InTrndtl> masterList) {

		List<InTrndtl> resultList = new ArrayList<>();
		for (InTrndtl data : masterList) {

			data = dao.procGetStockQty(data);
			resultList.add(data);
		}
		return resultList;

	}

	@Transactional
	public Map procGetBatchInfo(InTrn master) {
		Map result = dao.procGetBatchInfo(master);
		return result;

	}

	@Transactional
	public Map procUpdateGatePassFlag(Map<String, Object> data) {
		Map result = dao.procUpdateGatePassFlag(data);

		return result;
	}

	public String procReqSettlement(Map<String, Object> data) {
		dao.procReqSettlement(data);
		return "ok";
	}

}
