package com.pridesyserp.hc.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.PrProdProcess;
import com.pridesyserp.hc.jpa.repo.HcProdProcessRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1002Service {

	private final ModelService modelService;
	private final HcProdProcessRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> savePrProdProcess(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, PrProdProcess.class);
		return response;
	}
}
