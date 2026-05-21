/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrJobgroup;
import com.pridesyserp.hr.jpa.entity.HrJobgroupdtl;
import com.pridesyserp.hr.jpa.repo.HrJobgroupRepo;
import com.pridesyserp.hr.jpa.repo.HrJobgroupdtlRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1115Service {
    
@Autowired
    AuthService auth;
    @Autowired
    HrJobgroupRepo masterRepo;

    @Autowired
    HrJobgroupdtlRepo dtlRepo;

    @Autowired
    ModelService modelService;



    @Transactional
    public HrJobgroup saveJobgroup(HrJobgroup master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public List<HrJobgroupdtl> save(List<HrJobgroupdtl> masterList) {

        return modelService.saveDtls(dtlRepo, masterList);
    }

    @Transactional
    public boolean delete(Long mstNo) {
        dtlRepo.delete(mstNo);
        masterRepo.deleteById(mstNo);
        //JOBGROUP_NO
        return true;
    }

}


