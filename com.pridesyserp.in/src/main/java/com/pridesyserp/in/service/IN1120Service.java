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
import com.pridesyserp.in.jpa.entity.InGengatepass;
import com.pridesyserp.in.jpa.entity.InGengatepassdtl;
import com.pridesyserp.in.jpa.repo.InGengatepassRepo;
import com.pridesyserp.in.jpa.repo.InGengatepassdtlRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;

/**
 *
 * @author LENOVO
 */

@Service
public class IN1120Service {

	@Autowired
	AuthService auth;

	@Autowired
	InGengatepassRepo masterRepo;

	@Autowired
	InGengatepassdtlRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveLocation(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InGengatepass.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InGengatepass master = objectMapper.convertValue(masterData, InGengatepass.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.GENGATEPASS_NO = keyDao.getPk("IN_GENGATEPASS_NO");
			master.GENGATEPASS_ID = keyDao.getId(master.pickTableName(), "GENGATEPASS_ID", null,
					new Date(Calendar.getInstance().getTimeInMillis()), null, null, null, null, master.COMPANY_NO);

			modelService.bindAccessInfo(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGengatepass.class), master.pickNo());
			request.put("GENGATEPASS_NO", master.GENGATEPASS_NO);
			request.put("GENGATEPASS_ID", master.GENGATEPASS_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGengatepass.class, masterData);
			message = "Data Updated";
		}

		DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String keyDate = formatter.format(master.GENGATEPASS_DATE);
		master.TRN_LIST = master.GENGATEPASS_ID + " " + "(" + keyDate + ")";

		request.put("TRN_LIST", master.TRN_LIST);

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InGengatepassdtl.class);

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
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InGengatepass master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InGengatepassdtl dtl = objectMapper.convertValue(dtlData, InGengatepassdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.GENGATEPASS_NO = master.GENGATEPASS_NO;
				dtl.IN_GENGATEPASSDTL_NO = keyDao.getPk("IN_GENGATEPASSDTL_NO");
				modelService.bindAccessInfo(dtl);
				dtl = modelService.save(dtlRepo, dtl);

				data.put("GENGATEPASS_NO", dtl.GENGATEPASS_NO);
				data.put("IN_GENGATEPASSDTL_NO", dtl.IN_GENGATEPASSDTL_NO);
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
	public List<Map<String, Object>> saveGengatepassdtl(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, masterList, InGengatepassdtl.class);
		return response;
	}

	@Transactional
	public boolean deleteGengatePass(Long gengatePassNo) {

		dtlRepo.delete(gengatePassNo);
		masterRepo.deleteById(gengatePassNo);
		return true;
		// GENGATEPASS_NO

	}

}
