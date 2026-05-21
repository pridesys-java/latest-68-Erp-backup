package com.pridesyserp.in.service;

import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.in.jpa.entity.InEmpwiseCsItemcat;
import com.pridesyserp.in.jpa.repo.InEmpwiseCsItemcatRepo;

@Service
public class IN1257Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InEmpwiseCsItemcatRepo masterRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public List<Map<String, Object>> inEmpwiseCsItemcat(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, InEmpwiseCsItemcat.class);
		return response;
	}

}
