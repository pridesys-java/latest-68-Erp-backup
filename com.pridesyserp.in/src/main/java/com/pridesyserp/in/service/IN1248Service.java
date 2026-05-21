/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InCompanyConfig;
import com.pridesyserp.in.jpa.repo.InCompanyConfigRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 09 July 2025
 */

@Service
@RequiredArgsConstructor
public class IN1248Service {

	private final ModelService modelService;
	private final InCompanyConfigRepo companyConfigRepo;

	public List<Map<String, Object>> saveCompanyConfig(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(companyConfigRepo, request, InCompanyConfig.class);
		return response;
	}

}
