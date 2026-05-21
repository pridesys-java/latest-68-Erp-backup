/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrFaultmanagement;
import com.pridesyserp.hr.jpa.repo.HrFaultmanagementRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1043 Show Cause
 */
@Service
public class HR1043Service {

    @Autowired
    HrFaultmanagementRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public List<HrFaultmanagement> saveFaultManagementList(List<HrFaultmanagement> masterList) {

        return modelService.saveDtls(masterRepo, masterList);
    }

}
