/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrManpowerReqApp;
import com.pridesyserp.hr.jpa.repo.HrManpowerReqAppRepo;
import com.pridesyserp.hr.jpa.repo.HrManpowerReqRepo;
import com.pridesyserp.hr.jpa.repo.HrManpowerReqdtlRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1120 Manpower Strength Requisition Approval
 */
@Service
public class HR1120Service {
    
@Autowired
    AuthService auth;
    @Autowired
    HrManpowerReqAppRepo masterRepo;
    
    @Autowired
    HrManpowerReqRepo manPowerReqRepo;
    @Autowired
    HrManpowerReqdtlRepo manPowerReqdtlRepo;

    @Autowired
    ModelService modelService;

   
    @Transactional
    public List<HrManpowerReqApp> saveManPowerReq(List<HrManpowerReqApp> masterList) {

        return modelService.saveDtls(masterRepo, masterList);
    }
    

}
