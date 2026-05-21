/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1122Dao;
import com.pridesyserp.hr.dto.HR1122Dto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import com.pridesyserp.hr.jpa.repo.HrLeavetranRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1122Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrLeavetranRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    HR1122Dao dao;

    @Transactional
    public HrLeavetran save(HrLeavetran master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            master = modelService.save(masterRepo, master);
        }

        return master;
    }

    public List<HrLeavetran> processManual(List<HrLeavetran> masterList) {

        for (HrLeavetran data : masterList) {

            dao.processManual(data);

        }

        return masterList;

    }
    
    @Transactional
    public Map periodBalance(HR1122Dto data) {
          
        Map result = dao.processPeriodBalance(data);
        return result;
    }

//    @Transactional
//    public Map periodBalance(Long leaveNo, Long empNo, Date startPeriodDate,
//            Date endPeriodDate) {
//
//        Map result = dao.processPeriodBalance(leaveNo, empNo, startPeriodDate, endPeriodDate);
//        return result;
//    }

    public List<HrLeavetran> processMassEntry(List<HrLeavetran> masterList) {

        for (HrLeavetran data : masterList) {

            dao.processMassEntry(data);

        }

        return masterList;

    }

}
