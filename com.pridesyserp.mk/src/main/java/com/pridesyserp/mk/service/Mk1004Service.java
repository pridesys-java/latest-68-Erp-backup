/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.mk.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.mk.jpa.entity.MkIndustry;
import com.pridesyserp.mk.jpa.entity.MkNature;
import com.pridesyserp.mk.jpa.repo.MkIndustryRepo;
import com.pridesyserp.mk.jpa.repo.MkNatureRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 16 October 2025
 */

@Service
@RequiredArgsConstructor
public class Mk1004Service {

	private final ModelService modelService;
	private final MkNatureRepo natureRepo;
	private final MkIndustryRepo industryRepo;

	@Transactional
	public List<Map<String, Object>> saveOrgNature(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(natureRepo, request, MkNature.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveOrgIndustry(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(industryRepo, request, MkIndustry.class);
		return response;
	}

}
