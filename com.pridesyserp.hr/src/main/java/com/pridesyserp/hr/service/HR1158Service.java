/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEarlypol;
import com.pridesyserp.hr.jpa.repo.HrEarlypolRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1158Service {
    
 @Autowired
    AuthService auth;
    @Autowired
    HrEarlypolRepo masterRepo;

    @Autowired
    ModelService modelService;
     

    @Transactional
    public List<HrEarlypol> saveEarlypol(List<HrEarlypol> masterList) {
        return modelService.saveDtls(masterRepo, masterList);
    }

}

