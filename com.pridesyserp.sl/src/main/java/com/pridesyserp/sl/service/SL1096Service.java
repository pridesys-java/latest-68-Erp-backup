package com.pridesyserp.sl.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlDocFollowup;
import com.pridesyserp.sl.jpa.repo.SlDocFollowupRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SL1096Service {
	private final ModelService modelService;
	private final SlDocFollowupRepo docFollowupRepo;

	public List<Map<String, Object>> saveSlDocFollowup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(docFollowupRepo, request, SlDocFollowup.class);
		return response;
	}

}
