/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1005Dao;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.jpa.repo.SlCollectionRepo;
import com.pridesyserp.sl.jpa.repo.SlInvoiceRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1005Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlInvoiceRepo masterRepo;

	@Autowired
	SlCollectionRepo dtlCollectionRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SL1005Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveInvoice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlInvoice.class);
		if (request.get("DTL_LIST_COLLECTION") != null) {
			masterData.put("DTL_LIST_COLLECTION",
					modelService.getDtlList(request, "DTL_LIST_COLLECTION", SlCollection.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlInvoice master = objectMapper.convertValue(masterData, SlInvoice.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlInvoice.class, masterData);
		}

		if (master.DTL_LIST_COLLECTION != null) {
			List<Map<String, Object>> dtlList = saveDtlListCollection(master,
					(List<Map<String, Object>>) request.get("DTL_LIST_COLLECTION"), SlCollection.class);
			
			request.put("DTL_LIST", dtlList);
		}
		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtlListCollection(SlInvoice master,
			List<Map<String, Object>> dtlList, Class<SlCollection> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlCollection dtl = objectMapper.convertValue(dtlData, entityClass);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.SC_ID = keyDao.getId("SL_COLLECTION", "SC_ID", dtl.SC_NO, dtl.COLLECTION_DATE, null, null);
				dtl.SI_NO = master.pickNo();
				dtl = modelService.save(dtlCollectionRepo, dtl);
				
				data.put(commonService.getPkName(SlCollection.class), master.pickNo());
				data.put("SI_NO", dtl.SI_NO);
				data.put("SC_ID", dtl.SC_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				
				responseList.add(data);
				
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlCollectionRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long slNo) {
		dtlCollectionRepo.delete(slNo);
		masterRepo.deleteById(slNo);
		return true;
		// SI_NO
	}

	@Transactional
	public Map savePost(SlInvoice master) {

		Map result = dao.savePost(master);
		return result;

	}

}
