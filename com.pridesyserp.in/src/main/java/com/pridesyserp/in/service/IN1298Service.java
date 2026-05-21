package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InBrand;
import com.pridesyserp.in.jpa.repo.InBrandRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class IN1298Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    InBrandRepo masterRepo;

    @Transactional
    public List<Map<String, Object>> saveBrandList(List<Map<String, Object>> masterList) {
    	List<Map<String, Object>> response = modelService.saveDtl(masterRepo, masterList, InBrand.class);
		return response;
    }

}
