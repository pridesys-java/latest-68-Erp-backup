package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrSmpprod;
import com.pridesyserp.gr.jpa.repo.GrCnfAgentRepo;
import com.pridesyserp.gr.jpa.repo.GrSmpprodRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1412Service {

	private final ModelService modelService;
	private final GrSmpprodRepo smpprodRepo;

	@Transactional
	public List<Map<String, Object>> saveGrSmpprodList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(smpprodRepo, data, GrSmpprod.class);
		return response;
	}

}
