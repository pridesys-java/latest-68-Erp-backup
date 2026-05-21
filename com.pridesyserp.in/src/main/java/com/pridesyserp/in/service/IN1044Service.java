/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1044Dao;
import com.pridesyserp.in.jpa.entity.InBilldtl;
import com.pridesyserp.in.jpa.repo.InBilldtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 17-Mar-2025
 */

@Service
@RequiredArgsConstructor
public class IN1044Service {

	private final AuthService auth;
	private final ModelService modelService;
	private final InBilldtlRepo inBilldtlRepo;
	private final IN1044Dao dao;

	@Transactional
	public List<Map<String, Object>> saveInBillDtl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(inBilldtlRepo, request, InBilldtl.class);
		return response;
	}

	@Transactional
	public Map saveInTask(Map<String, Object> data) {
		Map result = dao.saveInTask(data);
		return result;

	}

}
