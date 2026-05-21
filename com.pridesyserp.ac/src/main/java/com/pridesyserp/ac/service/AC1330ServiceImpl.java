/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.pridesyserp.ac.jpa.entity.AcBudgetPaymentDtl;
import com.pridesyserp.ac.jpa.repo.AcBudgetPaymentDtlRepo;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AC1330ServiceImpl implements AC1330Service {
	private final ModelService modelService;
	private final AcBudgetPaymentDtlRepo dtlRepo;

	@Override
	public List<Map<String, Object>> save(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, data, AcBudgetPaymentDtl.class);
		return response;
	}

}
