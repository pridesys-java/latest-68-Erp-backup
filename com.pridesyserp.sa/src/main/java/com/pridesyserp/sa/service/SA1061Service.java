/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaAllowUser;
import com.pridesyserp.sa.jpa.repo.SaAllowUserRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SA1061Service {

	private final ModelService modelService;
	private final SaAllowUserRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> save(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, data, SaAllowUser.class);
		return response;
	}

}
