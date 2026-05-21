package com.pridesyserp.sl.service;


import java.sql.SQLException;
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
import com.pridesyserp.sl.dao.SL1018Dao;
import com.pridesyserp.sl.jpa.entity.SlDoc;
import com.pridesyserp.sl.jpa.entity.SlDocAttach;
import com.pridesyserp.sl.jpa.entity.SlDocDcdist;
import com.pridesyserp.sl.jpa.entity.SlDocdtl;
import com.pridesyserp.sl.jpa.entity.SlDocnameSetup;
import com.pridesyserp.sl.jpa.repo.SlDocAttachRepo;
import com.pridesyserp.sl.jpa.repo.SlDocDcdistRepo;
import com.pridesyserp.sl.jpa.repo.SlDocRepo;
import com.pridesyserp.sl.jpa.repo.SlDocdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlDocnameSetupRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SL1114Service {

	private final ModelService modelService;
	private final SlDocRepo masterRepo;
	private final SlDocAttachRepo attachRepo;
	private final SlDocDcdistRepo dcdistRepo;
	private final SlDocdtlRepo dtlRepo;
	private final SlDocnameSetupRepo docNameSetupRepo;
	private final AuthService authService;
	private final SpRepo spRepo;
	private final SL1018Dao dao;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveSlDoc(Map<String, Object> request) throws SQLException {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlDoc.class);
		if (request.get("slDocdtlList") != null) {
			masterData.put("slDocdtlList", modelService.getDtlList(request, "slDocdtlList", SlDocdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlDoc master = objectMapper.convertValue(masterData, SlDoc.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			String docId = getDocId(master);
			master.DOC_ID = docId;

			master = modelService.save(masterRepo, master);
			
			request.put(commonService.getPkName(SlDoc.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("DOC_ID", docId);
			
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlDoc.class, masterData);
		}

		if (master.slDocdtlList != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("slDocdtlList"), SlDocdtl.class);
			
			request.put("slDocdtlList", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		dao.postDbCommit(master);

		return request;
	}

	public List<Map<String, Object>> saveDocnameSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(docNameSetupRepo, request,
				SlDocnameSetup.class);
		return response;
	}

	public boolean delete(Long docNo) {
		masterRepo.deleteById(docNo);
		return true;
	}

	public String getDocId(SlDoc master) throws SQLException {

		String docId = null;
		Map<String, Object> params = new HashMap<String, Object>();

		try {

			params.put("P_CONTRACT_NO", master.SL_CONTRACT_NO);
			params.put("P_doc_date", master.DOC_DATE);
			params.put("P_DOC_TYPE", master.DOC_TYPE);
			params.put("P_REF_ID", master.DOC_REF_ID);
			params.put("G_COMPANY_NO", authService.getCompanyNo());
			params.put("G_USER_NO", authService.getUserNo());

			docId = spRepo.callFunctionString("FG_SL1018_DOC_ID", params);
			System.out.println(docId);

		} catch (Exception se) {
			se.printStackTrace();
			throw new RuntimeException("Error caused for " + se.getMessage());
		}

		return docId;
	}

	public List<Map<String, Object>> saveSlDocAttach(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(attachRepo, request, SlDocAttach.class);
		return response;
	}

	public List<Map<String, Object>> saveSlDocDcDist(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dcdistRepo, request, SlDocDcdist.class);
		return response;
	}

}
