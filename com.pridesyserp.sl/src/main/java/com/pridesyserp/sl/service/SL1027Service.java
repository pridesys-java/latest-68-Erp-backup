package com.pridesyserp.sl.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1027Dao;
import com.pridesyserp.sl.dto.SL1027PostUnpostValidaton;
import com.pridesyserp.sl.dto.SL1027PostVaoucher;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlCollectionAdjSiDist;
import com.pridesyserp.sl.jpa.repo.SlCollectionAdjSiDistRepo;
import com.pridesyserp.sl.jpa.repo.SlCollectionRepo;

@Service
public class SL1027Service {

	@Autowired
	AuthService auth;

	@Autowired
	SpRepo spRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	SlCollectionRepo masterRepo;

	@Autowired
	SL1027Dao dao;

	@Autowired
	SlCollectionAdjSiDistRepo slCollectionAdjSiDistRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSlCollection(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCollection.class);
		if (request.get("SL_COLLECTION_ADJ_SI_DIST") != null) {
			masterData.put("SL_COLLECTION_ADJ_SI_DIST",
					modelService.getDtlList(request, "SL_COLLECTION_ADJ_SI_DIST", SlCollectionAdjSiDist.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlCollection master = objectMapper.convertValue(masterData, SlCollection.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> map = new HashMap<>();
			map.put("p_pktype", "P");
			map.put("p_tab", "SL_COLLECTION");
			map.put("p_col", "SC_ID");
			map.put("p_length", 4);
			map.put("p_date", master.COLLECTION_DATE);
			dao.setVpd(0L);
			String scId = spRepo.callFunctionString("F_PKID", map);
			dao.setVpd(auth.getCompanyNo());
			master.SC_ID = scId;

			Map<String, Object> docRecMap = new HashMap<>();
			docRecMap.put("P_PAY_TYPE", master.PAY_TYPE);
			docRecMap.put("P_COLLECTION_DATE", master.COLLECTION_DATE);
			docRecMap.put("G_COMPANY_NO", auth.getCompanyNo());
			docRecMap.put("G_USER_NO", auth.getUserNo());

			String docRecNo = spRepo.callFunctionString("FG_SL1027_GENERATE_DOC_NO", docRecMap);
			master.DOC_REC_NO = docRecNo;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlCollection.class), master.pickNo());
			request.put("SC_ID", master.SC_ID);
			request.put("DOC_REC_NO", master.DOC_REC_NO);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCollection.class, masterData);
		}

		if (master.SL_COLLECTION_ADJ_SI_DIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(slCollectionAdjSiDistRepo, master,
					(List<Map<String, Object>>) request.get("SL_COLLECTION_ADJ_SI_DIST"),
					SlCollectionAdjSiDist.class);
			
			request.put("SL_COLLECTION_ADJ_SI_DIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;

	}

	public Map generateSlPostVoucher(SL1027PostVaoucher dto) {
		Map response = dao.generateSlPostVoucher(dto);
		return response;
	}

	public Map postUnpostValidation(SL1027PostUnpostValidaton dto) {
		Map response = dao.postUnpostValidation(dto);
		return response;
	}

}
