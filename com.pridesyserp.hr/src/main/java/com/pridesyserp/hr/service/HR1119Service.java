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
import com.pridesyserp.hr.jpa.entity.HrManpowerReq;
import com.pridesyserp.hr.jpa.repo.HrManpowerReqRepo;
import com.pridesyserp.hr.jpa.repo.HrManpowerReqdtlRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1119 Manpower Strength Requisition
 */
@Service
public class HR1119Service {
   @Autowired
    AuthService auth;
    @Autowired
    HrManpowerReqRepo masterRepo;

    @Autowired
    HrManpowerReqdtlRepo dtlRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    private KeyDao keyDao;
    @Transactional
    public HrManpowerReq save(HrManpowerReq master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

            master.MANPOWERREQ_ID = keyDao.getId(null, "MANPOWERREQ_ID", master.pickNo(), null, "HR_1119", null);

        }

        master = modelService.save(masterRepo, master);
        master.MANPOWERREQ_DATE_ID = master.MANPOWERREQ_ID + "-(" + master.REQ_DATE + " )";
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }
        return master;
    }

     @Transactional
    public boolean delete(Long manpoerNo) {
        dtlRepo.delete(manpoerNo);
        masterRepo.deleteById(manpoerNo);
        return true;
    }

}
//MANPOWERREQ_NO