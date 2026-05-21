package com.pridesyserp.hc.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcProducttype;
import com.pridesyserp.hc.jpa.repo.HcProducttypeRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1001Service {

	private final ModelService modelService;
	private final HcProducttypeRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> savePrProductType(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, HcProducttype.class);
		return response;
	}

}
