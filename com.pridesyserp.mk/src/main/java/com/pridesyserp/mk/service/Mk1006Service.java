/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.mk.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.mk.jpa.entity.MkOrgProjectStatus;
import com.pridesyserp.mk.jpa.repo.MkOrgProjectStatusRepo;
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
public class Mk1006Service {

	private final ModelService modelService;
	private final MkOrgProjectStatusRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveOrgProjectStatus(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, MkOrgProjectStatus.class);
		return response;
	}

}
