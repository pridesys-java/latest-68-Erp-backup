package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.repo.GrInReqdtlRepo;
import lombok.RequiredArgsConstructor;
import com.pridesyserp.gr.jpa.entity.InReqdtl;

@RequiredArgsConstructor
@Service
public class GR1614Service {

	private final ModelService modelService;
	private final GrInReqdtlRepo reqdtlRepo;

	public List<Map<String, Object>> saveList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(reqdtlRepo, data, InReqdtl.class);
		return response;
	}

}
