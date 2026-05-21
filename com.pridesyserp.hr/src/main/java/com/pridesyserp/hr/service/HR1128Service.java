/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1128Dao;
import java.sql.Date;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1128 Attendance Bonus Process
 */
@Service
public class HR1128Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1128Dao dao;

    @Transactional
    public Map processAttnBonus(Date pDate) {

        Map result = dao.processAttnBonus(pDate);
        return result;
    }
}
