/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrServiceItem;
import com.pridesyserp.hr.jpa.repo.HrServiceItemRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1326Service {

	@Autowired
	ModelService modelService;

	@Autowired
	HrServiceItemRepo masterRepo;

	public List<Map<String, Object>> saveServiceItem(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, HrServiceItem.class);
		return response;
	}
}
