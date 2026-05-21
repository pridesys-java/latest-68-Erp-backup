/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1033Dao;
import com.pridesyserp.sa.jpa.entity.SaVatRegistration;
import com.pridesyserp.sa.jpa.repo.SaVatRegistrationRepo;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1033Service {

	@Autowired
	AuthService auth;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SA1033Dao dao;

	@Autowired
	ModelService modelService;

	@Autowired
	SaVatRegistrationRepo masterRepo;

	public List<Map<String, Object>> saveSaVatRegistration(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, data, SaVatRegistration.class);
		return response;
	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
