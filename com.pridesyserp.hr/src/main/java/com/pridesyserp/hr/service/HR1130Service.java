/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEmpExitchecklist;
import com.pridesyserp.hr.jpa.repo.HrEmpExitchecklistRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HR1130Service {
	private final HrEmpExitchecklistRepo empExitchecklistRepo;
	private final ModelService modelService;

	public Object saveHrEmpExitchecklist(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(empExitchecklistRepo, data, HrEmpExitchecklist.class);
		return response;
	}

}
