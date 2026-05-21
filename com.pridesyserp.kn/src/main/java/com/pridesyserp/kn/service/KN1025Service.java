package com.pridesyserp.kn.service;

import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.GrQtnfab;
import com.pridesyserp.kn.jpa.repo.KnQtnfabRepo;



@Service
public class KN1025Service {
	@Autowired
    ModelService modelService;
	
	@Autowired
	KnQtnfabRepo knQtnfabRepo;
	
	@Transactional
	public List<GrQtnfab> knQtnfabList(List<GrQtnfab> data){
		
		return modelService.saveDtls(knQtnfabRepo, data);
	}
}
