/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrOtreq;
import com.pridesyserp.hr.jpa.repo.HrOtreqRepo;
import com.pridesyserp.hr.jpa.repo.HrOtreqdtlRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1000Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrOtreqRepo masterRepo;

    @Autowired
    HrOtreqdtlRepo dtlRepo;

    @Transactional
    public HrOtreq save(HrOtreq master) {
        modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
        master=modelService.save(masterRepo, master);
        master.DTL_LIST=modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        return master;
    }

  
}
