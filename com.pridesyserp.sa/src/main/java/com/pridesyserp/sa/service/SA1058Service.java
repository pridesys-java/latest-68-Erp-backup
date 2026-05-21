package com.pridesyserp.sa.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaUsermanual;
import com.pridesyserp.sa.jpa.repo.SaUsermanualRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author masum
 */

@Service
public class SA1058Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaUsermanualRepo saUsermanualRepo;

	@Transactional
	public List<Map<String, Object>> saveMenuInfo(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(saUsermanualRepo, data, SaUsermanual.class);
		return response;
	}

}
