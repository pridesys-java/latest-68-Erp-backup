package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrImport;
import com.pridesyserp.gr.jpa.repo.GrImportRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1818Service {

	private final ModelService modelService;
	private final GrImportRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> grImportList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, data, GrImport.class);
		return response;
	}

}
