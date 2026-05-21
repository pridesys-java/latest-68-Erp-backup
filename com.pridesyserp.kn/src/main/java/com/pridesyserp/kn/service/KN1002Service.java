package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.kn.dao.KN1002Dao;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.GrOrderfabsizedia;
import com.pridesyserp.kn.jpa.repo.KnOrderfabsizediaRepo;
import com.pridesyserp.kn.jpa.entity.GrOrderfabyarn;
import com.pridesyserp.kn.jpa.repo.KnOrderfabyarnRepo;
import com.pridesyserp.kn.jpa.entity.GrOrderfabService;
import com.pridesyserp.kn.jpa.repo.KnOrderfabServiceRepo;
import com.pridesyserp.kn.jpa.repo.KnOrderfabRepo;
import java.util.Map;
import org.springframework.http.HttpStatus;
import com.pridesyserp.kn.jpa.entity.GrOrderfabyarnstripe;
import com.pridesyserp.kn.jpa.repo.KnOrderfabyarnstripeRepo;
import com.pridesyserp.kn.jpa.entity.GrOrderfabConsumeCost;
import com.pridesyserp.kn.jpa.entity.GrOrderfabCost;
import com.pridesyserp.kn.jpa.repo.KnOrderfabConsumeCostRepo;
import com.pridesyserp.kn.jpa.repo.KnOrderfabCostRepo;
//#IMPORT_SECTION#

@Service
public class KN1002Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnOrderfabsizediaRepo knOrderfabsizediaRepo;

	@Autowired
	KnOrderfabyarnRepo knOrderfabyarnRepo;

	@Autowired
	KnOrderfabServiceRepo knOrderfabServiceRepo;

	@Autowired
	KnOrderfabRepo knOrderfabRepo;

	@Autowired
	private KN1002Dao kN1002Dao;

	@Autowired
	KnOrderfabConsumeCostRepo orderfabConsumeCostRepo;

	@Transactional
	public List<GrOrderfabsizedia> grOrderfabsizediaList(List<GrOrderfabsizedia> data) {
		return modelService.saveDtls(knOrderfabsizediaRepo, data);
	}

	@Transactional
	public List<GrOrderfabyarn> grOrderfabyarnList(List<GrOrderfabyarn> data) {
		return modelService.saveDtls(knOrderfabyarnRepo, data);
	}

	@Transactional
	public List<GrOrderfabService> grOrderfabServiceList(List<GrOrderfabService> data) {
		return modelService.saveDtls(knOrderfabServiceRepo, data);
	}

	@Transactional
	public AppResponse grOrderfabList(List<Map<String, Object>> params) {
		AppResponse response = null;

		for (Map<String, Object> data : params) {

			long sql_state = ParserUtils.getLong(data, "SQL_STATE");

			if (sql_state == 1) {
				response = kN1002Dao.insert(data);
			}

			if (sql_state == 2) {
				response = kN1002Dao.update(data);
			}

			if (sql_state == 3) {
				response = kN1002Dao.delete(data);
			}
		}

		return response;

	}

	@Autowired
	KnOrderfabyarnstripeRepo knOrderfabyarnstripeRepo;

	@Transactional
	public List<GrOrderfabyarnstripe> grOrderfabyarnstripeList(List<GrOrderfabyarnstripe> data) {
		return modelService.saveDtls(knOrderfabyarnstripeRepo, data);
	}

	@Autowired
	KnOrderfabCostRepo knOrderfabCostRepo;

	@Transactional
	public List<GrOrderfabCost> grOrderfabCostList(List<GrOrderfabCost> data) {
		return modelService.saveDtls(knOrderfabCostRepo, data);
	}

	public List<Map<String, Object>> grOrderfabConsumeCostList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(orderfabConsumeCostRepo, request,
				GrOrderfabConsumeCost.class);
		return response;
	}

}
