/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlDiscountPolicy;
import com.pridesyserp.sl.jpa.entity.SlGrpItemDispol;
import com.pridesyserp.sl.jpa.repo.SlDiscountPolicyRepo;
import com.pridesyserp.sl.jpa.repo.SlGrpItemDispolRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class SL1105Service {

	private final ModelService modelService;
	private final SlDiscountPolicyRepo discountPolicyRepo;
	private final SlGrpItemDispolRepo grpItemDispolRepo;

	public List<Map<String, Object>> saveDiscountPolicy(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(discountPolicyRepo, request, SlDiscountPolicy.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveGroupItemDiscountPolicy(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(grpItemDispolRepo, request, SlGrpItemDispol.class);
		return response;
	}

}
