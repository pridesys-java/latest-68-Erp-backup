package com.pridesyserp.hc.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.PrHandicraftprod;
import com.pridesyserp.hc.jpa.repo.HcHandicraftprodRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1006Service {

	private final ModelService modelService;
	private final HcHandicraftprodRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> savePrHandicraftprod(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, PrHandicraftprod.class);
		return response;
	}

}
