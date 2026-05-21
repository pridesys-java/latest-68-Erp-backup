/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrManpowerAllocationMst;
import com.pridesyserp.hr.jpa.repo.HrManpowerAllocationRepo;
import com.pridesyserp.hr.jpa.repo.HrManpowerAllocationMstRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1118 Opening Manpower Strength
 */
@Service
public class HR1118Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrManpowerAllocationMstRepo masterRepo;

    @Autowired
    HrManpowerAllocationRepo dtlRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public HrManpowerAllocationMst saveItems(HrManpowerAllocationMst master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (!master.DTL_LIST.isEmpty()) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public boolean delete(Long allMstNo) {
        dtlRepo.delete(allMstNo);
        masterRepo.deleteById(allMstNo);
        return true;
        //ALLOCATION_MST_NO
    }
}
