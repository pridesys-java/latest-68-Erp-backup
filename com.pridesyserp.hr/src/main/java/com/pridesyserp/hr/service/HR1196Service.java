/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrPrlApp;
import com.pridesyserp.hr.jpa.repo.HrPrlAppRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1196Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPrlAppRepo hrPrlAppRepo;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrPrlApp savePrlApp(HrPrlApp master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.PRL_APP_ID = keyDao.getId(master.pickTableName(), "PRL_APP_ID", master.EMP_NO);
        }
        return modelService.save(hrPrlAppRepo, master);
    }

    @Transactional
    public boolean deletePrl(Long PRL_APP_NO) {
        try {
            hrPrlAppRepo.deleteById(PRL_APP_NO);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
