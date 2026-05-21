package com.pridesyserp.kn.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.kn.jpa.entity.GrCmCosting;
import com.pridesyserp.kn.jpa.repo.KnCmCostingRepo;

@Service
public class KN1063Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnCmCostingRepo grCmCostingRepo;

	@Transactional
	public List<Map<String, Object>> grCmCostingList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grCmCostingRepo, data, GrCmCosting.class);
		return response;
	}
}
