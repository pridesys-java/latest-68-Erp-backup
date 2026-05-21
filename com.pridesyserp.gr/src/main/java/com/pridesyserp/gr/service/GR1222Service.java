package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrQtnacc;
import com.pridesyserp.gr.jpa.repo.GrQtnaccRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1222Service {

	private final ModelService modelService;
	private final GrQtnaccRepo grQtnaccRepo;

	@Transactional
	public List<Map<String, Object>> grQtnaccList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grQtnaccRepo, data, GrQtnacc.class);
		return response;
	}

}
