/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAttnExceptionMst;
import com.pridesyserp.hr.jpa.repo.HrAttnExceptionMstRepo;
import com.pridesyserp.hr.jpa.repo.HrAttnExceptionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1161Service {
    
@Autowired
    AuthService auth;
    @Autowired
    HrAttnExceptionMstRepo masterRepo;

    @Autowired
    HrAttnExceptionRepo dtlRepo;

    @Autowired
    ModelService modelService;



    @Transactional
    public HrAttnExceptionMst saveAttnExceptionMst(HrAttnExceptionMst master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);          
        master = modelService.save(masterRepo, master);        
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

   

    @Transactional
    public boolean delete(Long mstNo) {
        dtlRepo.delete(mstNo);
        masterRepo.deleteById(mstNo);
        //ATTN_EXCEPTION_MST_NO
        return true;
    }

}

