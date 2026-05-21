/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrSpAwardSetupLock;
import com.pridesyserp.hr.jpa.repo.HrSpAwardLockRepo;
import com.pridesyserp.hr.jpa.repo.HrSpAwardSetupLockRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1285Service {
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    HrSpAwardSetupLockRepo masterRepo;

    @Autowired
    HrSpAwardLockRepo masterRepo2;
    
        @Transactional
        public HrSpAwardSetupLock save(HrSpAwardSetupLock data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(masterRepo, data);
        }
        if (!data.HrSpAwardLock.isEmpty() && data.HrSpAwardLock.size()>0){
            data.HrSpAwardLock = modelService.saveDtls(masterRepo2,data,data.HrSpAwardLock);
        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
             masterRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
}
