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
import com.pridesyserp.in.dao.IN1069Dao;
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
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1069Service {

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
	IN1069Dao dao;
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
			master.ISSUED_FLAG = 1L;
			master = modelService.save(masterRepo, master);
			DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
			String keyDate = formatter.format(master.TRN_DATE);
			master.TRN_LIST = master.TRN_ID + " " + "(" + keyDate + ")";

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_LIST", master.TRN_LIST);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {

			List<Map<String, Object>> dtlList = saveDtls(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtl.class);

			request.put("DTL_LIST", dtlList);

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

			dtlTrn.TRN_NO = master.TRN_NO;
			dtlTrn.REQ_NO = master.REQ_NO;
			dtlTrn.TRN_DATE = master.TRN_DATE;
			dtlTrn.CURR_BU = master.CURR_BU;
			// EXECUTE QUERY4;
			dtlTrn.FLAG = 2L;
			modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
			dtlTrn.ORIG_SQL_STATE = dtlTrn.SQL_STATE;

			if (dtlTrn.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO != null && dtlTrn.P_NO >= 0 && master.REQ_NO != null) {
					dao.trndtlReqChk(dtlTrn);
					dtlTrn = modelService.save(dtlRepo, dtlTrn);
				}

				data.put(commonService.getPkName(InTrndtl.class), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("TRN_NO", master.TRN_NO);
				data.put("P_NO", dtlTrn.P_NO);

			} else if ((dtlTrn.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE)) {

				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

				if (dtlTrn.P_NO != null && dtlTrn.P_NO >= 0 && master.REQ_NO != null) {
					dao.trndtlReqChk(dtlTrn);
					commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
				} else {
					throw new IllegalArgumentException(
							"Stock balance must be gratter than zero(0). Your Stock balance is " + dtlTrn.P_NO);
				}

			}

			if (dtlTrn.P_NO != null && dtlTrn.P_NO >= 0) {
				if (data.get("DTL_LIST_ITEM_SRL") != null) {
					List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlItemsrlRepo, master,
							(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

					data.put("DTL_LIST_ITEM_SRL", srlDtlList);
				}

				if (data.get("DTL_LIST_LOCATION") != null) {
					List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlLocationRepo, master,
							(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

					data.put("DTL_LIST_LOCATION", srlDtlList);
				}
			} 
			if ((dtlTrn.ORIG_SQL_STATE == Model.SQL_STATE_DELETE)) {
				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
			}

			responseList.add(data);
		}

		return responseList;
	}

	@Transactional
	public List<InTrndtl> procGetPopulatedBatch(List<InTrndtl> masterList) {
		for (InTrndtl data : masterList) {
			dao.procPopulatedBatch(data);
		}
		return masterList;

	}

	@Transactional
	public List<InTrndtl> procGetStockQty(List<InTrndtl> masterList) {
		for (InTrndtl data : masterList) {

			dao.procGetStockQty(data);
		}
		return masterList;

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

}
