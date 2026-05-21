/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1129Dao;
import com.pridesyserp.hr.dao.HR1136Dao;
import com.pridesyserp.hr.dto.HR136Dto;

import com.pridesyserp.hr.jpa.entity.HrTransfer;

import com.pridesyserp.hr.jpa.repo.HrTransferRepo;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1129 Promotion(Mahmud)
 */
@Service
public class HR1129Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrTransferRepo masterRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;
        @Autowired
    KeyDao keyDao;

    @Autowired
    HR1136Dao dao;
     @Autowired
    HR1129Dao daoProc;


   @Transactional 
    public List<HR136Dto> saveTransfer(List<HR136Dto> masterList) {

        for (HR136Dto data : masterList) {
           data.TRANSFER_NO = keyDao.getPk("HR_TRANSFER");
           data.SS_CREATOR = auth.getUserNo();
           data.SS_OG_NO = auth.getCompanyNo();
           data.SS_MODIFIER = auth.getUserNo();
           data.COMPANY_NO = auth.getCompanyNo();
           data = dao.saveTransfer(data);           
           data=daoProc.saveTransfer(data);

        }

        return masterList;

    }
  
    @Transactional
    public void processDeleteTransfer(HrTransfer data) {

        daoProc.processDeleteTransfer(data);

    }

    @Transactional
    public Map getBasicGross(Long empNo, Date transferDate, Double oldBasic, Double basic) {

        Map result = daoProc.getBasicGross(empNo, transferDate, oldBasic, basic);
        return result;

    }


    @Transactional
    public List<HrTransfer> processPromotionMass(List<HrTransfer> masterList) {

        for (HrTransfer data : masterList) {
            data = daoProc.processPromotionMass(data);

        }

        return masterList;

    }
   

}