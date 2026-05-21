package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InPiterm;
import com.pridesyserp.in.jpa.entity.InPitermSetup;
import com.pridesyserp.in.jpa.entity.InPitermTemplate;
import com.pridesyserp.in.jpa.entity.InPitermTemplatedtl;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InSuppoffer;
import com.pridesyserp.in.jpa.entity.InSuppofferAddCharge;
import com.pridesyserp.in.jpa.entity.InSuppofferdtl;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.repo.InItemcostRepo;
import com.pridesyserp.in.jpa.repo.InPitermRepo;
import com.pridesyserp.in.jpa.repo.InPitermSetupRepo;
import com.pridesyserp.in.jpa.repo.InPitermTemplateRepo;
import com.pridesyserp.in.jpa.repo.InPitermTemplatedtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqsupplierRepo;
import com.pridesyserp.in.jpa.repo.InSuppofferAddChargeRepo;
import com.pridesyserp.in.jpa.repo.InSuppofferRepo;
import com.pridesyserp.in.jpa.repo.InSuppofferdtlRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderdtlRepo;
import com.pridesyserp.in.jpa.repo.InWotermRepo;

import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
public class IN1019Service {

	@Autowired
	AuthService auth;

	@Autowired
	SpRepo spRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	InSuppofferRepo masterRepo;

	@Autowired
	InSuppofferdtlRepo dtlRepo;

	@Autowired
	InSuppofferAddChargeRepo suppofferAddChargeRepo;

	@Autowired
	InPitermRepo pitermRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Autowired
	InPitermTemplateRepo pitermTemplateRepo;

	@Autowired
	InPitermTemplatedtlRepo pitermTemplatedtlRepo;

	@Autowired
	InPitermSetupRepo pitermSetupRepo;

	@Transactional
	public Map<String, Object> saveInSupplierOffier(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InSuppoffer.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InSuppoffer master = objectMapper.convertValue(masterData, InSuppoffer.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("P_SUPPLIER_ID", request.get("SUPPLIER_ID"));
			map.put("P_OFFER_DATE", master.OFFER_DATE);
			map.put("G_COMPANY_NO", auth.getCompanyNo());
			if (master.SUPPOFFER_ID == null || master.SUPPOFFER_ID.trim().isEmpty()) {
				String gengatepassId = spRepo.callFunctionString("FG_IN1019_ID_GEN", map);
				master.SUPPOFFER_ID = gengatepassId;
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InSuppoffer.class), master.pickNo());
			request.put("SUPPOFFER_ID", master.SUPPOFFER_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InSuppoffer.class, masterData);
		}

		

		if (request.get("IN_SUPPOFFERDTL") != null) {
			List<Map<String, Object>> updatedSaveDtl = new ArrayList<Map<String, Object>>();
			for (Map<String, Object> sDtl : (List<Map<String, Object>>) request.get("IN_SUPPOFFERDTL")) {
				if (sDtl.get("PACK_UOM_NO") == null) {
					sDtl.put("PACK_UOM_NO", sDtl.get("UOM_NO"));
				}

				if (sDtl.get("UNIT_CONVERSION") == null) {
					sDtl.put("UNIT_CONVERSION", 1);
				}
				updatedSaveDtl.add(sDtl);
			}

			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) updatedSaveDtl, InSuppofferdtl.class);

			request.put("IN_SUPPOFFERDTL", dtlList);
		}

		if (request.get("IN_SUPPOFFER_ADD_CHARGE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(suppofferAddChargeRepo, master,
					(List<Map<String, Object>>) request.get("IN_SUPPOFFER_ADD_CHARGE"), InSuppofferAddCharge.class);

			request.put("IN_SUPPOFFER_ADD_CHARGE", dtlList);
		}

		if (request.get("IN_PITERM") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(pitermRepo, master,
					(List<Map<String, Object>>) request.get("IN_PITERM"), InPiterm.class);

			request.put("IN_PITERM", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

	public List<Map<String, Object>> saveInPiterm(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(pitermRepo, request, InPiterm.class);
		return response;
	}

	public Map<String, Object> saveInPitermTemplate(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, InPitermTemplate.class);
		if (request.get("IN_PITERM_TEMPLATEDTL") != null) {
			masterData.put("IN_PITERM_TEMPLATEDTL",
					modelService.getDtlList(request, "IN_PITERM_TEMPLATEDTL", InPitermTemplatedtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InPitermTemplate master = objectMapper.convertValue(masterData, InPitermTemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(pitermTemplateRepo, master);

			request.put(commonService.getPkName(InPitermTemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPitermTemplate.class, masterData);
		}

		if (master.IN_PITERM_TEMPLATEDTL != null) {
			List<Map<String, Object>> dtlList5 = modelService.saveDtl(pitermTemplatedtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_PITERM_TEMPLATEDTL"), InPitermTemplatedtl.class);

			request.put("IN_PITERM_TEMPLATEDTL", dtlList5);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			pitermTemplateRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public List<Map<String, Object>> saveInPitermSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(pitermSetupRepo, request, InPitermSetup.class);
		return response;
	}

}
