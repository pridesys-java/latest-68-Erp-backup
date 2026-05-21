/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrFuelLubricantBillPolicy;
import com.pridesyserp.hr.jpa.repo.HrFuelLubricantBillPolicyRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1324Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    HrFuelLubricantBillPolicyRepo HrFuelLubricantBillPolicyRepo;

    @Transactional
    public List<HrFuelLubricantBillPolicy> save(List<HrFuelLubricantBillPolicy> data) {
        return modelService.saveDtls(HrFuelLubricantBillPolicyRepo, data);
    }
    
}
