/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1078Dao;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.repo.HrTransferRepo;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1078 Promotion
 */
@Service
public class HR1078Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrTransferRepo masterRepo;

    @Autowired
    SpRepo spRepo;
    @Autowired
    HR1078Dao dao;

    //1
    @Transactional
    public Map getBasicGross(Long empNo, Date transferDate, Double oldBasic, Double basic) {

        Map result = dao.getBasicGross(empNo, transferDate, oldBasic, basic);
        return result;

    }

    //2
    @Transactional
    public Map processIncrRecord(HrTransfer data) {
        Map result = dao.processIncrRecord(data);

        return result;

    }

    //3
    @Transactional
    public List<HrTransfer> processPromotion(List<HrTransfer> masterList) {

        for (HrTransfer data : masterList) {

            data = dao.processPromotion(data);
            masterList.set(masterList.indexOf(data), data);
        }

        return masterList;

    }

    //5
    @Transactional
    public List<HrTransfer> processDelete(List<HrTransfer> masterList) {

        for (HrTransfer data : masterList) {
            data = dao.processDelete(data);
        masterRepo.updateAfterDelete(data.TRANSFER_NO);
        }

        return masterList;

    }

    //4
  // @Transactional
    public List<HrTransfer> saveTransfer(List<HrTransfer> masterList) {

        for (HrTransfer master : masterList) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.OLD_COMPANY_NO = auth.getCompanyNo();
            master.NEW_COMPANY_NO = auth.getCompanyNo();
            master = modelService.save(masterRepo, master);       
            master = dao.saveTransfer(master);
            master = modelService.save(masterRepo, master);
//            masterRepo.updateAfterSave(master.NEXT_TRANSFER_NO, master.TRANSFER_DATE);
          

        }
        return masterList;
    }

}
