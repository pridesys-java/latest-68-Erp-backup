/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1132Dao;
import com.pridesyserp.hr.jpa.entity.HrMobileAllowProcess;
import com.pridesyserp.hr.jpa.repo.HrMobileAllowProcessRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 *  HR_1132  Mobile Allowance Process
 */
@Service
public class HR1132Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrMobileAllowProcessRepo masterRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;
    
      @Autowired
      HR1132Dao dao;


   
    
    
    @Transactional
    public Map processMobileAllow(Map<String, Object> data) {

        Map result=dao.processMobileAllow(data);      
       
       
        return result;
    }

    @Transactional
    public List<HrMobileAllowProcess> saveMobileAllownce(List<HrMobileAllowProcess> masterList) {

        return modelService.saveDtlsWithId(masterRepo, masterList);
    }
}
