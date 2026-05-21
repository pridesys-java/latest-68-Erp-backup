/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrMobileAllow;
import com.pridesyserp.hr.jpa.repo.HrMobileAllowRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1131 Mobile Bill Allowance
 */
@Service
public class HR1131Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrMobileAllowRepo masterRepo;

    @Autowired
    ModelService modelService;

   
@Transactional
    public List<HrMobileAllow> saveMobileAllowance(List<HrMobileAllow> masterList) {

        return modelService.saveDtlsWithId(masterRepo, masterList);
    }
}
