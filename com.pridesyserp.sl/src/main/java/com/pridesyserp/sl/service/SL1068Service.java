/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlDcDtl;
import com.pridesyserp.sl.jpa.entity.SlPiCommPayment;
import com.pridesyserp.sl.jpa.repo.SlDcDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlPiCommPaymentRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1068Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SlPiCommPaymentRepo masterRepo;

	@Autowired
	SlDcDtlRepo slDcDtlRepo;

	@Transactional
	public List<Map<String, Object>> savePiCommPayment(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, SlPiCommPayment.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveSlDcDtl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slDcDtlRepo, request, SlDcDtl.class);
		return response;
	}

}
