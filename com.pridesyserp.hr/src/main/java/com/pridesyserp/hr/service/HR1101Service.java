/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrOtreqdtl;
import com.pridesyserp.hr.jpa.repo.HrOtempRepo;
import com.pridesyserp.hr.jpa.repo.HrOtreqdtlRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1101 Over Time Approval
 */
@Service
public class HR1101Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrOtreqdtlRepo masterRepo;

    @Autowired
    HrOtempRepo dtlRepo;

    @Transactional
    public HrOtreqdtl save(HrOtreqdtl master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (!master.DTL_LIST.isEmpty()) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public boolean delete(HrOtreqdtl master) {
        dtlRepo.delete(master.pickNo());
        masterRepo.deleteById(master.pickNo());
        return true;
    }
}
