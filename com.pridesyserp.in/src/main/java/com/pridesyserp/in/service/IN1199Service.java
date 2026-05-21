/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InProcurer;
import com.pridesyserp.in.jpa.repo.InProcurerRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IN1199Service {

	private final ModelService modelService;
	private final InProcurerRepo masterRepo;

	public List<Map<String, Object>> saveInProcurer(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, InProcurer.class);
		return response;
	}

}
