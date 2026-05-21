/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAttnbonusadj;
import com.pridesyserp.hr.jpa.repo.HrAttnbonusadjRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 *HR_1134 Attendance Bonus Adjustment
 */
@Service
public class HR1134Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrAttnbonusadjRepo masterRepo;

    @Autowired
    ModelService modelService;

       @Transactional
    public List<HrAttnbonusadj> save(List<HrAttnbonusadj> masterList) {
        
        return modelService.saveDtls(masterRepo, masterList);
    }

}
