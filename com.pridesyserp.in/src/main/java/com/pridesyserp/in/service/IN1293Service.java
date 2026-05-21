package com.pridesyserp.in.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InPurAppTemplate;
import com.pridesyserp.in.jpa.entity.InPurAppTemplateDtl;
import com.pridesyserp.in.jpa.repo.InPurAppTemplateRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.in.jpa.repo.InPurAppTemplateDtlRepo;

/**
 *
 * @author Java
 */
@Service
public class IN1293Service {

	@Autowired
	KeyDao keyDao;

	@Autowired
	ModelService modelService;

	@Autowired
	InPurAppTemplateRepo masterRepo;

	@Autowired
	InPurAppTemplateDtlRepo dtlRepo;

	@Transactional
	public List<Map<String, Object>> saveMasterList(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, masterList, InPurAppTemplate.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveDtlList(List<Map<String, Object>> dtlList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, dtlList, InPurAppTemplateDtl.class);
		return response;
	}

}
