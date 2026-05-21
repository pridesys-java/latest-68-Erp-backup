package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InCompanyConfig;
import com.pridesyserp.in.jpa.repo.InCompanyConfigRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 15th September 2025
 */

@Service
@RequiredArgsConstructor
public class IN1091Service {

	private final ModelService modelService;
	private final InCompanyConfigRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveInCompanyConfig(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, InCompanyConfig.class);
		return response;
	}

}
