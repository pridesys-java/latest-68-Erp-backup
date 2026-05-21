package com.pridesyserp.pr.service;

import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.pr.jpa.entity.PrInComposition;
import com.pridesyserp.pr.jpa.repo.PrInCompositionRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1057Service {
	private final PrInCompositionRepo compositionRepo;
	private final ModelService modelService;
	private final CommonService commonService;

	@Transactional
	public List<Map<String, Object>> savePrInComposition(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(compositionRepo, dataList, PrInComposition.class);
		return response;
	}
}
