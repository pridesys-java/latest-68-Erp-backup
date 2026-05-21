/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEarnLeavePolicy;
import com.pridesyserp.hr.jpa.repo.HrEarnLeavePolicyRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1165Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    HrEarnLeavePolicyRepo masterRepo;
    
    @Transactional
    public List<HrEarnLeavePolicy> save(List<HrEarnLeavePolicy> data) {
        return modelService.saveDtls(masterRepo, data);
    }
    
}
