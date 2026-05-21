/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1136Dao;
import com.pridesyserp.hr.dto.HR136Dto;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.repo.BmLetterRepo;
import com.pridesyserp.hr.jpa.repo.HrTransferRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1136 Transfer and  Promotion
 */
@Service
public class HR1136Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrTransferRepo masterRepo;

    @Autowired
    BmLetterRepo bmLetterRepo;
    @Autowired
    SpRepo spRepo;

    @Autowired
    KeyDao keyDao;

    @Autowired
    HR1136Dao dao;

    @Transactional
    public Map getValidationIncrRecord(HrTransfer data) {

        Map result = dao.getValidationIncrRecord(data);

        return result;

    }

    @Transactional
    public List<HrTransfer> processDelete(List<HrTransfer> masterList) {

        for (HrTransfer data : masterList) {
            data = dao.processDelete(data);

        }
        return masterList;
    }

  //  KeyDao keyDao;
     @Transactional
    public HR136Dto saveProcessTransfer(HR136Dto master) {

        master.TRANSFER_NO = keyDao.getPk("HR_TRANSFER");
        master.SS_CREATOR = auth.getUserNo();
        master.SS_OG_NO = auth.getCompanyNo();
        master.SS_MODIFIER = auth.getUserNo();
        master.COMPANY_NO = auth.getCompanyNo();
        master = dao.saveTransfer(master);  

        master = dao.saveProcessTransfer(master);

        return master;
    }

    @Transactional
    public HrTransfer saveTransfer(HrTransfer data) {
        
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
            //run post procedure
            data = dao.runPostProc(data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            
            data = modelService.save(masterRepo, data);
            //run post procedure
            data = dao.runPostProc(data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(data.pickNo());
        }
        return data;
    }

}
