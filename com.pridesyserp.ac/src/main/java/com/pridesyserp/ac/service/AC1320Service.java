/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcBusinessArea;
import com.pridesyserp.ac.jpa.repo.AcBusinessAreaRepo;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AC1320Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	AcBusinessAreaRepo masterRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	KeyDao keyDao;

	public AcBusinessArea saveAcBusinessArea(AcBusinessArea data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(masterRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(masterRepo, data);
		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
