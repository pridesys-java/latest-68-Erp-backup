/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAllowdedExcp;
import com.pridesyserp.hr.jpa.repo.HrAllowdedExcpRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1164Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrAllowdedExcpRepo masterRepo;

    @Autowired
    ModelService modelService;
    
    @Transactional
    public List<HrAllowdedExcp> saveAllowdedExcp(List<HrAllowdedExcp> masterList) {

        for (HrAllowdedExcp master : masterList) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            if (master.SQL_STATE == master.SQL_STATE_INSERT) {
                master.ALLOWDED_EXCP_ID = master.ALLOWDED_EXCP_NO.toString();
            }           
            master = modelService.save(masterRepo, master);
            if (master.SQL_STATE == master.SQL_STATE_DELETE) {
                masterRepo.deleteById(master.pickNo());
            }

        }

        return masterList;
    }

}
