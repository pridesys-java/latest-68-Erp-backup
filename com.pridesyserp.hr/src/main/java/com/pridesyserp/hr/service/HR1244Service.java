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
import com.pridesyserp.hr.dao.HR1244Dao;
import com.pridesyserp.hr.jpa.entity.HrPrlApp;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import com.pridesyserp.hr.jpa.repo.HrPrlAppRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on August 30, 2022
 */
@Service
public class HR1244Service {

    @Autowired
    AuthService auth;

    @Autowired
    HrAttendanceRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    HrPrlAppRepo hrPrlAppRepo;

    @Autowired
    HR1244Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrPrlApp savePrlApp(HrPrlApp master) {
        if (master.SQL_STATE == 1) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.COMPANY_NO = auth.getCompanyNo();
            master = modelService.save(hrPrlAppRepo, master);
            master.PRL_APP_ID = dao.getPrlAppNo(master);
        }
        master = modelService.save(hrPrlAppRepo, master);
        return master;
    }

    @Transactional
    public boolean deletePrl(Long PRL_APP_NO) {
        hrPrlAppRepo.deleteById(PRL_APP_NO);
        return true;
    }

    @Transactional
    public HrPrlApp hrPrlApp(HrPrlApp data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPrlAppRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPrlAppRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPrlAppRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

}
