/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1032Dao;
import com.pridesyserp.hr.dto.HR1139Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.repo.HrIncrementRepo;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * Increment HR_1032
 */
@Service
public class HR1032Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrIncrementRepo masterRepo;
    @Autowired
    SpRepo spRepo;
    @Autowired
    HR1032Dao dao;
    
    
 

   
//beed dao
    @Transactional
    public List<HR1139Dto> processApplyDefIncrement(List<HR1139Dto> masterList) {

        String Date = new SimpleDateFormat("yyy-MM-dd", Locale.getDefault()).format(new Date());

        for (HR1139Dto data : masterList) {

            data = dao.processApplyDefIncrement(data,Date);
        }

        return masterList;
    }
//need dao
    @Transactional
    public List<HR1139Dto> processApplyIncrement(List<HR1139Dto> masterList) {
        for (HR1139Dto data : masterList) {

             data = dao.processApplyIncrement(data);           

        }

        return masterList;

    }
//need dao
    @Transactional
    public List<HR1139Dto> processMassDelete(List<HR1139Dto> masterList) {

        for (HR1139Dto data : masterList) {
            data = dao.processMassDelete(data);

        }

        return masterList;

    }

  
//need  dao
     @Transactional
    public List<HR1139Dto> procDelete(List<HR1139Dto> masterList) {

        for (HR1139Dto data : masterList) {
            data = dao.procDelete(data);

        }

        return masterList;

    }
//need dao
    @Transactional
    public List<HR1139Dto> getIncrementList(List<HR1139Dto> masterList) {

        for (HR1139Dto data : masterList) {

            data = dao.getIncrementList(data);

        }

        return masterList;

    }

    //need  dao
    @Transactional
    public List<HrIncrement> saveremoveIncrement(List<HrIncrement> masterList) {

        for (HrIncrement master : masterList) {

            master = dao.saveremoveIncrement(master);

        }

        return masterList;

    }

}
