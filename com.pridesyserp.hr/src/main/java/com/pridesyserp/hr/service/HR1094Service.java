/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;

import com.pridesyserp.hr.jpa.entity.HrLine;
import com.pridesyserp.hr.jpa.repo.HrLineRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1094 Line Setup
 */
@Service
public class HR1094Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrLineRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    KeyDao keyDao;
    
    @Transactional
    public List<HrLine> saveLine(List<HrLine> masterList) {
        
        for (HrLine master : masterList) {
            master.UNIT_ID = auth.getCompanyNo();
            
            modelService.bindAccessInfoWithNoWhenInsert(master);
            if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
                masterRepo.deleteById(master.pickNo());
            } else {
                master = modelService.save(masterRepo, master);
            }
            
        }
        
        return masterList;
    }
    
}
