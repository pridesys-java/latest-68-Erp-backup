/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.mk.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.mk.jpa.entity.MkContactPerson;
import com.pridesyserp.mk.jpa.repo.MkContactPersonRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 20 October 2025
 */

@Service
@RequiredArgsConstructor
public class Mk1007Service {

	private final ModelService modelService;
	private final MkContactPersonRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveContactPerson(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, MkContactPerson.class);
		return response;
	}

}
