/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.dao.HRDashBoardDao;
import com.pridesyserp.hr.dto.HRDashBoard;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HRDashBoardService {

    @Autowired
    HRDashBoardDao dao;

    @Transactional
    public List funcGetTotalEmp(HRDashBoard data) {
        return dao.funcGetTotalEmp(data);
    }

    @Transactional
    public List funcGetAbsent(HRDashBoard data) {
        return dao.funcGetAbsent(data);
    }

    @Transactional
    public List funcGetProfessionalIncrement(HRDashBoard data) {
        return dao.funcGetProfessionalIncrement(data);
    }

    @Transactional
    public List funcGetWeeklyOTHour(HRDashBoard data) {
        return dao.funcGetWeeklyOTHour(data);
    }

    @Transactional
    public List funcGetManPowerStrength(HRDashBoard data) {
        return dao.funcGetManPowerStrength(data);
    }

}
