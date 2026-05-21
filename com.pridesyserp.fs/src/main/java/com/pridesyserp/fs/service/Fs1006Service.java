/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.fs.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fs.dao.Fs1006Dao;
import com.pridesyserp.fs.jpa.entity.InItemsrl;
import com.pridesyserp.fs.jpa.entity.InLocation;
import com.pridesyserp.fs.jpa.entity.InTrn;
import com.pridesyserp.fs.jpa.entity.InTrndtl;
import com.pridesyserp.fs.jpa.repo.FsInItemsrlRepo;
import com.pridesyserp.fs.jpa.repo.FsInLocationRepo;
import com.pridesyserp.fs.jpa.repo.FsInTrnRepo;
import com.pridesyserp.fs.jpa.repo.FsInTrndtlRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Fs1006Service {

	private final FsInTrnRepo masterRepo;
	private final FsInTrndtlRepo dtlRepo;
	private final FsInLocationRepo dtlLocationRepo;
	private final FsInItemsrlRepo dtlItemsrlRepo;
	private final ModelService modelService;
	private final Fs1006Dao dao;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		ObjectMapper objectMapper = new ObjectMapper();
		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			String id = dao.getTrnId(master);
			master.TRN_ID = id;
			master.TRNTYPE_NO = 396L;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("TRNTYPE_NO", master.TRNTYPE_NO);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("IN_TRNDTL") != null) {
			List<Map<String, Object>> dtlList = saveInTrnDtl(master,
					(List<Map<String, Object>>) request.get("IN_TRNDTL"), InTrndtl.class);

			request.put("IN_TRNDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInTrnDtl(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtl = objectMapper.convertValue(dtlData, InTrndtl.class);

			dtl.ORIG_SQL_STATE = dtl.SQL_STATE;

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);

				dao.fs1006TrndtlPostInsert(master,dtl);
				
				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRN_NO", dtl.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.fs1006TrndtlPreUpdate(master, dtl, dtlData);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.fs1006TrndtlPreDelete(master, dtl, dtlData);
				dtlRepo.deleteById(dtl.TRND_NO);
			}

			responseList.add(data);
		}
		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveInLocation(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, request, InLocation.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInItemsrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, request, InItemsrl.class);
		return response;
	}

}
