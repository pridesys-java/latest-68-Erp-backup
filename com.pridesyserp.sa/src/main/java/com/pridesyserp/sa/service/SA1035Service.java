package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.common.DateRangeChecker;
import com.pridesyserp.sa.dao.SA1034Dao;
import com.pridesyserp.sa.jpa.entity.SaFinancialPolicy;
import com.pridesyserp.sa.jpa.entity.SaFinancialPolicyDtl;
import com.pridesyserp.sa.jpa.repo.SaFinancialPolicyDtlRepo;
import com.pridesyserp.sa.jpa.repo.SaFinancialPolicyRepo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1035Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaFinancialPolicyRepo masterRepo;

	@Autowired
	SaFinancialPolicyDtlRepo dtlRepo;

	@Autowired
	SA1034Dao dao;

	@Autowired
	DateRangeChecker<SaFinancialPolicyDtl> dateRangeChecker;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSaTableWiseSequence(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaFinancialPolicy.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaFinancialPolicy master = objectMapper.convertValue(masterData, SaFinancialPolicy.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaFinancialPolicy.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaFinancialPolicy.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			boolean isValidDateRange = dateRangeChecker
					.checkDateRange((List<SaFinancialPolicyDtl>) request.get("DTL_LIST"));
			if (isValidDateRange) {
				List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
						(List<Map<String, Object>>) request.get("DTL_LIST"), SaFinancialPolicyDtl.class);

				request.put("DTL_LIST", dtlList);
			} else {
				throw new IllegalArgumentException("EFECTIVE_FROM_DATE must be lower then EFECTIVE_TO_DATE");
			}

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

//	public SaFinancialPolicy saveSaTableWiseSequence(SaFinancialPolicy data) {
//
//		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
//			data = modelService.save(masterRepo, data);
//		}
//		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
//			modelService.bindAccessInfoWithNoWhenInsert(data);
//			data = modelService.save(masterRepo, data);
//		}
//
//		if (!data.DTL_LIST.isEmpty()) {
//			boolean isValidDateRange = dateRangeChecker.checkDateRange(data.DTL_LIST);
//			if (isValidDateRange) {
//				data.DTL_LIST = modelService.saveDtls(dtlRepo, data, data.DTL_LIST);
//			} else {
//				throw new IllegalArgumentException("EFECTIVE_FROM_DATE must be lower then EFECTIVE_TO_DATE");
//			}
//
//		}
//
//		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
//			masterRepo.deleteById(data.pickNo());
//		}
//
//		return data;
//	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

	@Transactional
	public boolean deleteChild(Long id) {
		dtlRepo.deleteById(id);
		return true;
	}

}
