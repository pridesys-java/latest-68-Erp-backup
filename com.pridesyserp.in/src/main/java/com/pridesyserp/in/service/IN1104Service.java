package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1104Dao;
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
 * @author Md. Meher Dewan on 16 September 2025
 */

@Service
public class IN1104Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InTrnRepo masterRepo;

	@Autowired
	InTrndtlRepo dtlRepo;

	@Autowired
	InLocationRepo dtlLocationRepo;

	@Autowired
	InItemsrlRepo dtlItemsrlRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	private IN1104Dao dao;

	@Transactional
	public Map<String, Object> saveFinishGoodsReceive(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> result = dao.in1104TrnPreInsert(master);
			if (result.get("P_OUT_CODE") != null && result.get("P_OUT_CODE").toString().equals("001")) {
				master.ITEM_TYPE = result.get("P_OUT_ITEM_TYPE") != null ? result.get("P_OUT_ITEM_TYPE").toString()
						: null;
				master.TRN_ID = result.get("P_OUT_TRN_ID") != null ? result.get("P_OUT_TRN_ID").toString() : null;
				master.RCV_FLAG = result.get("P_OUT_RCV_FLAG") != null
						? Long.parseLong(result.get("P_OUT_RCV_FLAG").toString())
						: 0;
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("ITEM_TYPE", master.ITEM_TYPE);
			request.put("RCV_FLAG", master.RCV_FLAG);
			request.put("TRN_ID", master.TRN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			Map<String, Object> result = dao.in1104TrnPreUpdate(master);
			if (result.get("P_OUT_CODE") != null && result.get("P_OUT_CODE").toString().equals("001")) {
				master.ITEM_TYPE = result.get("P_OUT_ITEM_TYPE") != null ? result.get("P_OUT_ITEM_TYPE").toString()
						: null;
				master.RCV_FLAG = result.get("P_OUT_RCV_FLAG") != null
						? Long.parseLong(result.get("P_OUT_RCV_FLAG").toString())
						: 0;

				masterData.put("ITEM_TYPE", master.ITEM_TYPE);
				masterData.put("RCV_FLAG", master.RCV_FLAG);
				
				request.put("ITEM_TYPE", master.ITEM_TYPE);
				request.put("RCV_FLAG", master.RCV_FLAG);
			}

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

				Map<String, Object> result = dao.in1104TrndtlPreInsert(master, dtlTrn);
				if (result.get("P_OUT_CODE") != null && result.get("P_OUT_CODE").toString().equals("001")) {
					dtlTrn.UNIT_PRICE = result.get("P_OUT_UNIT_PRICE") != null
							? Double.parseDouble(result.get("P_OUT_UNIT_PRICE").toString())
							: 0;
				}

				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
				data.put("message", dtlTrn.TRND_NO + " inserted successfully!");
			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Map<String, Object> result = dao.in1104TrndtlPreUpdate(master, dtlTrn);
				if (result.get("P_OUT_CODE") != null && result.get("P_OUT_CODE").toString().equals("001")) {
					dtlTrn.UNIT_PRICE = result.get("P_OUT_UNIT_PRICE") != null
							? Double.parseDouble(result.get("P_OUT_UNIT_PRICE").toString())
							: 0;

					dtlData.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
					data.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
				}

				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);

				data.put("message", dtlTrn.TRND_NO + " updated successfully!");
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locDtlList = modelService.saveDtl(dtlLocationRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locDtlList);
			}

			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}
			responseList.add(data);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {

				dao.in1104TrndtlPreDelete(master, dtlTrn);

				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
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

				dao.in1104ItemsrlPreInsert(srlDtl);
				srlDtl = modelService.save(dtlItemsrlRepo, srlDtl);

				data.put("message", srlDtl.ITEMSRL_NO + " inserted successfully!");
				data.put(commonService.getPkName(entityClass), srlDtl.pickNo());
				data.put("TRND_NO", srlDtl.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (srlDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.in1104ItemsrlPreUpdate(master, trnDtl, srlDtl);
				commonService.updateBySqlQueryForDynamicJson(srlDtl.pickTableName(), entityClass, dtlData);
				data.put("message", srlDtl.ITEMSRL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (srlDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.in1104ItemsrlPreDelete(master, trnDtl, srlDtl);
				dtlItemsrlRepo.deleteById(srlDtl.pickNo());
				data.put("message", srlDtl.ITEMSRL_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

}
