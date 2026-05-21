/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrJobreason;
import com.pridesyserp.hr.jpa.repo.HrJobreasonRepo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 *HR_1057 Job Reason Setup
 */
@Service
public class HR1057Service {

    @Autowired

    AuthService auth;
    @Autowired
    HrJobreasonRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public List<HrJobreason> saveJobReason(List<HrJobreason> masterList) {
        
        return modelService.saveDtls(masterRepo, masterList);
    }
}
