/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1003Dao;
import com.pridesyserp.in.dao.IN1264Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqsupplierRepo;

import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
public class IN1264Service {

	@Autowired
	AuthService auth;
	
	@Autowired
	ModelService modelService;

	@Autowired
	IN1264Dao dao;

	@Transactional
	public Map<String, Object> inSuppoffStatusUpd(Map<String, Object> data) {
		return dao.inSuppoffStatusUpd(data);
	}
}
