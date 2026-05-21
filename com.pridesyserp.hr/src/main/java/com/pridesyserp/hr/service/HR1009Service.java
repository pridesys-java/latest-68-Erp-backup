/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1009Dao;
import com.pridesyserp.hr.dao.HR1082Dao;
import com.pridesyserp.hr.dto.HrConfigDto;
import com.pridesyserp.hr.jpa.entity.HrConfig;
//import com.pridesyserp.hr.jpa.entity.HrConfig;
import com.pridesyserp.hr.jpa.entity.HrShift;
import com.pridesyserp.hr.jpa.entity.HrShiftdtl;
import com.pridesyserp.hr.jpa.repo.HrConfigRepo;
//import com.pridesyserp.hr.jpa.repo.HrConfigRepo;
import com.pridesyserp.hr.jpa.repo.HrShiftRepo;
import com.pridesyserp.hr.jpa.repo.HrShiftdtlRepo;

import lombok.RequiredArgsConstructor;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1009 Time & Shift
 */

@Service
@RequiredArgsConstructor
public class HR1009Service {

	private final AuthService auth;
	private final ModelService modelService;
	private final HrShiftRepo masterRepo;
	private final HrShiftdtlRepo dtlRepo;
	private final HrConfigRepo hrConfigRepo;
	private final HR1009Dao dao;
	private final KeyDao keyDao;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveShift(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HrShift.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrShift master = objectMapper.convertValue(masterData, HrShift.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrShift.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrShift.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> list = saveDtlList(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					HrShiftdtl.class);

			request.put("DTL_LIST", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveDtlList(HrShift master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			if (data.get("INSEC_OUT_TIME_GRACE") != null
					&& Long.parseLong(data.get("INSEC_OUT_TIME_GRACE").toString()) > 0) {
				data.put("INSEC_OUT_TIME_GRACE", Long.parseLong(data.get("INSEC_OUT_TIME_GRACE").toString()) / 60);
			}

			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			HrShiftdtl dtl = objectMapper.convertValue(dtlData, HrShiftdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.SHIFT_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				dao.hr1009ShiftEnddateUpd(dtl.SHIFT_NO);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SHIFT_NO", dtl.SHIFT_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

	@Transactional
	public HrConfig saveConfig(HrConfig master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			hrConfigRepo.deleteById(master.pickNo());
		} else {
			master = modelService.save(hrConfigRepo, master);
		}
		return master;
	}

	@Transactional
	public HrConfigDto saveConfigData(HrConfigDto data) {

		data.SS_CREATOR = auth.getUserNo();
		data.SS_OG_NO = auth.getCompanyNo();
		data.SS_MODIFIER = auth.getUserNo();
		data.COMPANY_NO = auth.getCompanyNo();
		data.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new Date());

		data = dao.saveConig(data);
		return data;
	}

	@Transactional
	public Map saveServiceItem(Map<String, Object> data) {

		Map<String, Object> pram = new HashMap();
		Long configNo = ParserUtils.getLong(data, "HR_CONFIG_NO");
		Long startDay = ParserUtils.getLong(data, "HR_WEEK_START_DAY");
		Long weekEnd1 = ParserUtils.getLong(data, "HR_WEEKEND1");
		Long weekEnd2 = ParserUtils.getLong(data, "HR_WEEKEND2");
		Long oficeHour = ParserUtils.getLong(data, "HR_OFFICE_HOUR");
		String pDtae = ParserUtils.getString(data, "SYSDATE");
		Long user = auth.getUserNo();

		hrConfigRepo.update(configNo, startDay, weekEnd1, weekEnd2, oficeHour, user, pDtae);
		return data;

	}

	@Transactional
	public boolean delete(Long shiftNo) {
		dtlRepo.delete(shiftNo);
		masterRepo.deleteById(shiftNo);
		return true;
		// SHIFT_NO
	}
}
