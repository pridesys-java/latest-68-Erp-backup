/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1042Dao;
import com.pridesyserp.sa.jpa.entity.SaCompanyInsurance;
import com.pridesyserp.sa.jpa.repo.SaCompanyInsuranceRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1042Service {

	@Autowired
	SA1042Dao dao;

	@Autowired
	ModelService modelService;

	@Autowired
	SaCompanyInsuranceRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveSaCompanyInsurance(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, data, SaCompanyInsurance.class);
		return response;
	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
