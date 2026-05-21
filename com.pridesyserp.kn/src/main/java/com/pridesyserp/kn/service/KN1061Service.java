package com.pridesyserp.kn.service;
/**
*
* @author Sohel Ahmed
*/
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.KnAccdefloc;
import com.pridesyserp.kn.jpa.repo.KnAccdeflocRepo;

@Service
public class KN1061Service {
	@Autowired
	ModelService modelService;

	@Autowired
	KnAccdeflocRepo knAccdeflocRepo;

	@Transactional
	public List<KnAccdefloc> knAccdefloc(List<KnAccdefloc> data) {
		return modelService.saveDtls(knAccdeflocRepo, data);
	}
}
