/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrExitchecklist;
import com.pridesyserp.hr.jpa.repo.HrExitchecklistRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HR1026Service {
    
    private final ModelService modelService;
    private final HrExitchecklistRepo exitchecklistRepo;
    
	public List<Map<String, Object>> saveExitchecklist(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(exitchecklistRepo, data, HrExitchecklist.class);
		return response;
	} 
 
}
