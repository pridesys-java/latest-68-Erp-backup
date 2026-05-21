/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1036Dao;
import com.pridesyserp.hr.jpa.entity.BmLetter;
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
 * HR_1036 Transfer/Promotion
 */
@Service
public class HR1036Service {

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
    HR1036Dao dao;

   

    @Transactional
    public HrTransfer saveProcessTransfer(HrTransfer master) {

        if(master.SQL_STATE == Model.SQL_STATE_INSERT){
            master = modelService.bindAccessInfoWithNoWhenInsert(master);
        }
        master = modelService.save(masterRepo, master);
        master = dao.saveProcessTransfer(master);

        return master;
    }

    @Transactional
    public List<BmLetter> saveItems(List<BmLetter> masterList) {

        return modelService.saveDtls(bmLetterRepo, masterList);
    }

    @Transactional
    public List<HrTransfer> saveTranserData(List<HrTransfer> masterList) {

        return modelService.saveDtls(masterRepo, masterList);

    }

    @Transactional
    public List<HrTransfer> processMassEntry(List<HrTransfer> masterList) {

        for (HrTransfer data : masterList) {

            data = dao.processMassEntry(data);

        }

        return masterList;

    }

    @Transactional
    public Map processDelete(HrTransfer data) {
        Map result = dao.processDelete(data);

        return result;

    }

    @Transactional
    public Map getEmpGrossBasic(HrTransfer data) {
        Map result = dao.getEmpGrossBasic(data);

        return result;

    }
}
