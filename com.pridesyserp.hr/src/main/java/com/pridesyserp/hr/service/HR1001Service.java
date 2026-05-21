
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrBu;
import com.pridesyserp.hr.jpa.entity.HrBuDtl;
import com.pridesyserp.hr.jpa.repo.HrBuRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pridesyserp.hr.jpa.repo.HrBuDtlRepo;
import com.pridesyserp.hr.dao.HR1001Dao;

@Service
public class HR1001Service {
	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	HrBuRepo masterRepo;

	@Autowired
	HrBuDtlRepo hrBuDtlRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	HR1001Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveHrBu(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HrBu.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrBu master = objectMapper.convertValue(masterData, HrBu.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrBu.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrBu.class, masterData);
		}

		if (request.get("hrBuDtl") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(hrBuDtlRepo, master,
					(List<Map<String, Object>>) request.get("hrBuDtl"), HrBuDtl.class);
			request.put("hrBuDtl", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

	@Transactional
	public boolean delete(Long buNo) {
		hrBuDtlRepo.delete(buNo);
		masterRepo.deleteById(buNo);
		return true;
	}

}
