package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrAccdefloc;
import com.pridesyserp.gr.jpa.repo.GrAccdeflocRepo;

@Service
public class GR1127Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrAccdeflocRepo grAccdeflocRepo;

	@Transactional
	public List<Map<String, Object>> grAccdefloc(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grAccdeflocRepo, data, GrAccdefloc.class);
		return response;
	}

}
