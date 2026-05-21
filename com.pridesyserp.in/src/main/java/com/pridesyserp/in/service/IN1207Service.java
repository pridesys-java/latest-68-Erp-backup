/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InItemAttribute;
import com.pridesyserp.in.jpa.repo.InItemAttributeRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 7th August 2025
 */

@Service
public class IN1207Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InItemAttributeRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveInItemAttribute(List<Map<String, Object>> request) {
		for (Map<String, Object> item : request) {
			if (item.get("ITEM_NO") == null) {
				throw new IllegalArgumentException("ITEM_NO should not be emply");
			}
		}

		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, InItemAttribute.class);
		return response;
	}

}
