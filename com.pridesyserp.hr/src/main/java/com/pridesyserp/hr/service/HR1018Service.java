/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1018Dao;
import com.pridesyserp.hr.dto.HR1018Dto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * HR_1018_PAY_SALARY
 */
@Service
public class HR1018Service {

    @Autowired
    AuthService auth;
    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1018Dao dao;

    
    public List<HR1018Dto> saveSalary(List<HR1018Dto> dataList) {

        for (HR1018Dto salaryData : dataList) {

            dao.saveSalary(salaryData);

        }

        return dataList;

    }

}
