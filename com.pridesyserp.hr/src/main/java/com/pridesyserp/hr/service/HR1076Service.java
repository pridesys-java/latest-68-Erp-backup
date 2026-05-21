/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.repo.HrEmpAlternateTaxsalRepo;
import com.pridesyserp.hr.jpa.entity.HrEmpAlternateTaxsal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1076 TAX_SALARY
 */
@Service
public class HR1076Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrEmpAlternateTaxsalRepo masterRepo;

    @Autowired
    ModelService modelService;

   
     @Transactional
    public List<HrEmpAlternateTaxsal> save(List<HrEmpAlternateTaxsal> masterList) {

        return modelService.saveDtlsWithId(masterRepo, masterList);
    }

}
