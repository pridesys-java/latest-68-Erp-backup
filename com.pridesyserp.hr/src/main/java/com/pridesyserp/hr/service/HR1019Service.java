/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrOtreqdtl;

import com.pridesyserp.hr.jpa.entity.HrSpeallded;

import com.pridesyserp.hr.jpa.repo.HrSpealldedRepo;
import com.pridesyserp.hr.jpa.repo.HrSpealldeddtlRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1019Service {
    
@Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrSpealldedRepo masterRepo;

    @Autowired
    HrSpealldeddtlRepo dtlRepo;

    @Transactional
    public HrSpeallded save(HrSpeallded master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
       // master.MANPOWERREQ_DATE_ID=master.()
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST != null) {

            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }
    @Transactional
    public boolean delete(Long spallededNo) {
        dtlRepo.delete(spallededNo);
        masterRepo.deleteById(spallededNo);
        return true;
    }

  
}

