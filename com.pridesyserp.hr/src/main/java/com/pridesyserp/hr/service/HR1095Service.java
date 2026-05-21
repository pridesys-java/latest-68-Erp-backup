/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEmpTransport;
import com.pridesyserp.hr.jpa.repo.HrEmpTransportRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1095 Bus User
 */
@Service
public class HR1095Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrEmpTransportRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public List<HrEmpTransport> save(List<HrEmpTransport> masterList) {       
       

        return modelService.saveDtls(masterRepo, masterList);
    }
}
