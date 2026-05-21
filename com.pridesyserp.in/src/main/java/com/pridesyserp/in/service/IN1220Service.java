package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InEmpwiseItemCategory;
import com.pridesyserp.in.jpa.repo.InEmpwiseItemCategoryRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 21 September 2025
 */

@Service
public class IN1220Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InEmpwiseItemCategoryRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveEmapwiseItemCategory(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, data, InEmpwiseItemCategory.class);
		return response;
	}

}
