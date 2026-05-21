/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlSalesrep;
import com.pridesyserp.sl.jpa.repo.SlSalesrepRepo;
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
public class SL1104Service {

	private final ModelService modelService;
	private final SlSalesrepRepo salesRepRepo;

	@Transactional
	public List<Map<String, Object>> saveSalesOfferInformation(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(salesRepRepo, request, SlSalesrep.class);
		return response;
	}

}
