/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrOthallowded;
import com.pridesyserp.hr.jpa.repo.HrOthalldeddtlRepo;
import com.pridesyserp.hr.jpa.repo.HrOthallowdedRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1079 Other Allowance & Deduction
 */
@Service
public class HR1079Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrOthallowdedRepo masterRepo;

    @Autowired
    HrOthalldeddtlRepo dtlRepo;

    @Transactional
    public HrOthallowded save(HrOthallowded master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST!=null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public boolean delete(Long othAllDedNo) {
        dtlRepo.delete(othAllDedNo);
        masterRepo.deleteById(othAllDedNo);
        return true;
    }
}
