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
import com.pridesyserp.sl.dao.SL1055Dao;
import com.pridesyserp.sl.jpa.entity.SlOrder;
import com.pridesyserp.sl.jpa.entity.SlOrderdtl;
import com.pridesyserp.sl.jpa.repo.SlOrderRepo;
import com.pridesyserp.sl.jpa.repo.SlOrderdtlRepo;

import java.util.ArrayList;
import java.util.HashMap;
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
public class SL1055Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlOrderRepo masterRepo;
	@Autowired
	SlOrderdtlRepo dtlRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SL1055Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public SlOrder saveslOrder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlOrder.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlOrderdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlOrder master = objectMapper.convertValue(masterData, SlOrder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.SO_NO = keyDao.getPk("BM_SO_NO", "SO_NO", null);
			master.SO_ID = keyDao.getId("SL_ORDER", "SO_ID", null, master.ORDER_DATE, "SL_1055", master.CUSTOMER_ID);
			modelService.bindAccessInfo(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlOrder.class), master.pickNo());
			request.put("SO_NO", master.SO_NO);
			request.put("SO_ID", master.SO_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlOrder.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlOrderdtl.class);
			
			request.put("DTL_LIST", dtlList);
		}

		return master;
	}
	
	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(SlOrder master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlOrderdtl dtl = objectMapper.convertValue(dtlData, SlOrderdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfo(dtl);
				dtl.SO_DTL_NO = keyDao.getPk("BM_SO_DTL_NO", "SO_DTL_NO", null);
				dtl.SO_NO = master.pickNo();
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SO_DTL_NO", dtl.SO_DTL_NO);
				data.put("SO_NO", dtl.SO_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				
				responseList.add(data);
				
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long soNo) {
		dtlRepo.delete(soNo);

		masterRepo.deleteById(soNo);
		return true;
		// SO_NO
	}

	@Transactional
	public Map getCutHistory(SlOrder master) {

		Map result = dao.getCutHistory(master);
		return result;

	}

	@Transactional
	public Map procGetPrice(SlOrder master) {

		Map result = dao.procGetPrice(master);
		return result;

	}

}
