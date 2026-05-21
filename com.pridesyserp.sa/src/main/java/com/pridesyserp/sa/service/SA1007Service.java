/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaCompRepfooter;
import com.pridesyserp.sa.jpa.entity.SaSubMenu;
import com.pridesyserp.sa.jpa.repo.SaSubMenuRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.sa.jpa.repo.SaCompRepfooterRepo;

/**
 * @author LENOVO
 */

@Service
public class SA1007Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaSubMenuRepo masterRepo;

	@Autowired
	SaCompRepfooterRepo reportFooterRepo;

	@Transactional
	public List<Map<String, Object>> saveSaSubMenu(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, SaSubMenu.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveReportFooterInfo(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(reportFooterRepo, request, SaCompRepfooter.class);
		return response;
	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

	@Transactional
	public boolean deleteMenuItemReportFooter(Long id) {
		reportFooterRepo.deleteById(id);
		return true;
	}

}
