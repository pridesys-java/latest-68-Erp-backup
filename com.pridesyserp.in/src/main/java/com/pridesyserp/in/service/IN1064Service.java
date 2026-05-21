package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InMcAccountsSetup;
import com.pridesyserp.in.jpa.repo.InMcAccountsSetupRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Pridesys
 */

@Service
public class IN1064Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InMcAccountsSetupRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveMcInventoryAccountsSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, InMcAccountsSetup.class);
		return response;

	}

}
