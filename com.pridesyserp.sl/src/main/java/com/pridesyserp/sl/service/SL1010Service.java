/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlTran;
import com.pridesyserp.sl.jpa.repo.SlTranRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 22 July 2025
 */

@Service
public class SL1010Service {

	@Autowired
	ModelService modelService;

	@Autowired
	SlTranRepo dtlRepo;

	@Transactional
	public List<Map<String, Object>> saveSalesPeriod(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, request, SlTran.class);
		return response;
	}

}
