package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrQtn;
import com.pridesyserp.gr.jpa.entity.GrQtnDtl;
import com.pridesyserp.gr.jpa.entity.GrQtnSize;
import com.pridesyserp.gr.jpa.entity.GrQtnfab;
import com.pridesyserp.gr.jpa.entity.GrQtnoffer;
import com.pridesyserp.gr.jpa.repo.GrQtnDtlRepo;
import com.pridesyserp.gr.jpa.repo.GrQtnRepo;
import com.pridesyserp.gr.jpa.repo.GrQtnSizeRepo;
import com.pridesyserp.gr.jpa.repo.GrQtnfabRepo;
import com.pridesyserp.gr.jpa.repo.GrQtnofferRepo;
//#IMPORT_SECTION#

@Service
public class GR1211Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrQtnRepo masterRepo;

	@Autowired
	GrQtnfabRepo grQtnfabRepo;

	@Autowired
	GrQtnofferRepo grQtnofferRepo;

	@Autowired
	GrQtnDtlRepo grQtnDtlRepo;

	@Autowired
	GrQtnSizeRepo grQtnSizeRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	AuthService auth;

	@Autowired
	CommonService commonService;

	@Transactional
	public GrQtn grQtnSingle(GrQtn data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(masterRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);

			Map<String, Object> param = new HashMap<>();
			param.put("P_BUYER_NO", data.END_BUYER_NO);
			param.put("P_BUYERSEASON_NO", data.BUYERSEASON_NO);
			param.put("P_YEAR", String.valueOf(data.YEAR));
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());
			Map qtnMap = spRepo.callProcedure("PG_GR1211_GENERATE_QTN_ID", param);
			if (qtnMap != null && qtnMap.get("P_MSG") != null) {
				data.QTN_ID = qtnMap.get("P_MSG").toString();
			}

			data = modelService.save(masterRepo, data);
		}
		if (data.GR_QTNFAB != null) {
			data.GR_QTNFAB = modelService.saveDtls(grQtnfabRepo, data, data.GR_QTNFAB);
		}
		if (data.GR_QTNOFFER != null) {
			data.GR_QTNOFFER = modelService.saveDtls(grQtnofferRepo, data, data.GR_QTNOFFER);
		}
		if (data.GR_QTNQTYDTL != null) {
			data.GR_QTNQTYDTL = modelService.saveDtls(grQtnDtlRepo, data, data.GR_QTNQTYDTL);
		}
		if (data.GR_QTNSIZE != null) {
			data.GR_QTNSIZE = modelService.saveDtls(grQtnSizeRepo, data, data.GR_QTNSIZE);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public Map<String, Object> saveGrQtn(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrQtn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrQtn master = objectMapper.convertValue(masterData, GrQtn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_BUYER_NO", master.END_BUYER_NO);
			param.put("P_BUYERSEASON_NO", master.BUYERSEASON_NO);
			param.put("P_YEAR", String.valueOf(master.YEAR));
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());
			Map qtnMap = spRepo.callProcedure("PG_GR1211_GENERATE_QTN_ID", param);
			if (qtnMap != null && qtnMap.get("P_MSG") != null) {
				master.QTN_ID = qtnMap.get("P_MSG").toString();
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrQtn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("QTN_ID", master.QTN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrQtn.class, masterData);
		}

		if (request.get("GR_QTNFAB") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grQtnfabRepo, master,
					(List<Map<String, Object>>) request.get("GR_QTNFAB"), GrQtnfab.class);

			request.put("GR_QTNFAB", list);
		}
		if (request.get("GR_QTNOFFER") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grQtnofferRepo, master,
					(List<Map<String, Object>>) request.get("GR_QTNOFFER"), GrQtnoffer.class);

			request.put("GR_QTNOFFER", list);
		}
		if (request.get("GR_QTNQTYDTL") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grQtnDtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_QTNQTYDTL"), GrQtnDtl.class);

			request.put("GR_QTNQTYDTL", list);
		}
		if (request.get("GR_QTNSIZE") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grQtnSizeRepo, master,
					(List<Map<String, Object>>) request.get("GR_QTNSIZE"), GrQtnSize.class);

			request.put("GR_QTNSIZE", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
