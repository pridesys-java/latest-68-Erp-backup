package com.pridesyserp.hc.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.PrPriceratepolicy;
import com.pridesyserp.hc.jpa.repo.HcPriceratepolicyRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1004Service {

	private final ModelService modelService;
	private final HcPriceratepolicyRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> savePrPriceRatePolicy(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, PrPriceratepolicy.class);
		return response;
	}

}
