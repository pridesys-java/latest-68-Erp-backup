/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1138Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1138Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1138Dao dao;

    @Transactional
    public Map processAttn(HrAttendance master) {

        Map result = dao.processAttn(master);
        master.OUT_MSG = result.get("P_OUT_MSG").toString();

        return result;
    }

    @Transactional
    public Map processGenOutTime(HrAttendance master) {

        Map result = dao.processGenOutTime(master);
        master.OUT_MSG = result.get("P_OUT_MSG").toString();

        return result;
    }
}
