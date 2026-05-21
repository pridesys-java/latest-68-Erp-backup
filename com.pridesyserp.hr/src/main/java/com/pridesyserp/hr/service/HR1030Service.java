/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEmpExitchecklist;
import com.pridesyserp.hr.jpa.repo.HrEmpExitchecklistRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HR1030Service {
	private final ModelService modelService;
	private final HrEmpExitchecklistRepo empExitchecklistRepo;

	public List<Map<String, Object>> saveEmpExitchecklist(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(empExitchecklistRepo, dataList,
				HrEmpExitchecklist.class);
		return response;
	}
}
