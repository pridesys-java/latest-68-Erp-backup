/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InGengatereturn;
import com.pridesyserp.in.jpa.entity.InGengatereturndtl;
import com.pridesyserp.in.jpa.entity.SlDeliveryChallan;
import com.pridesyserp.in.jpa.entity.SlDeliveryChallandtl;
import com.pridesyserp.in.jpa.entity.SlDeliveryRoll;
import com.pridesyserp.in.jpa.repo.SlDeliveryChallanRepo;
import com.pridesyserp.in.jpa.repo.SlDeliveryChallandtlRepo;
import com.pridesyserp.in.jpa.repo.SlDeliveryRollRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1150Service {

	@Autowired
	AuthService auth;
	@Autowired
	SlDeliveryChallanRepo masterRepo;
	@Autowired
	SlDeliveryChallandtlRepo dtlRepo;
	@Autowired
	SlDeliveryRollRepo deliveryRollRepo;

	@Autowired
	ModelService modelService;
	@Autowired
	private KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse save(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, SlDeliveryChallan.class);

		ObjectMapper objectMapper = new ObjectMapper();
		SlDeliveryChallan master = objectMapper.convertValue(masterData, SlDeliveryChallan.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			master.CHALLAN_NO = keyDao.getPk(master.pickTableName(), "CHALLAN_NO", null);

			master.CHALLAN_ID = keyDao.getId(master.pickTableName(), "CHALLAN_ID", master.pickNo(), master.CHALLAN_DATE,
					"IN_1150", null);

			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put("CHALLAN_NO", master.CHALLAN_NO);
			request.put("CHALLAN_ID", master.CHALLAN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlDeliveryChallan.class, masterData);
			message = "Data Updated";
		}

		DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String keyDate = formatter.format(master.CHALLAN_DATE);
		master.TRN_LIST = master.CHALLAN_ID + " " + "(" + keyDate + ")";
		
		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlDeliveryChallandtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	

	@Transactional
	public List<Map<String, Object>> saveDeleveryRoll(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(deliveryRollRepo, masterList, SlDeliveryRoll.class);
		return response;

	}

	@Transactional
	public boolean deleteChalan(Long chalanNo) {
		deliveryRollRepo.delete(chalanNo);
		dtlRepo.delete(chalanNo);
		masterRepo.deleteById(chalanNo);
		return true;
		// CHALAN_NO

	}

	@Transactional
	public boolean deleteChalanDtl(Long chalaDtlNo) {
		deliveryRollRepo.deleteDtl(chalaDtlNo);
		dtlRepo.deleteById(chalaDtlNo);

		return true;

		// CHALANDTL_NO
	}
}
