/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1149Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrAttendanceRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public HrAttendance save(HrAttendance master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        } else {
            master = modelService.save(masterRepo, master);
        }

        return master;
    }

}
