/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcCompanyWiseDateSetup;
import com.pridesyserp.ac.jpa.repo.AcCompanyWiseDateSetupRepo;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */

@Service
@RequiredArgsConstructor
public class AC1124ServiceImpl implements AC1124Service {

	private final AcCompanyWiseDateSetupRepo repo;
	private final ModelService modelService;

	@Override
	@Transactional
	public List<Map<String, Object>> saveSetup(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(repo, data, AcCompanyWiseDateSetup.class);
		return response;
	}

}
