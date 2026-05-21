/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InDistanceParameter;
import com.pridesyserp.in.jpa.repo.InDistanceParameterRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1195Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    InDistanceParameterRepo masterRepo;

    @Autowired
    SpRepo spRepo;
    @Autowired
    KeyDao keyDao;

    @Transactional
    public List<Map<String, Object>> saveDistanceParameter(List<Map<String, Object>> masterList) {
    	List<Map<String, Object>> response = modelService.saveDtl(masterRepo, masterList, InDistanceParameter.class);
		return response;
    }

}
