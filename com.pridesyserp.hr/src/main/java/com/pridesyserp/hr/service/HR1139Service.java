/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1139Dao;
import com.pridesyserp.hr.dto.HR1139Dto;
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
public class HR1139Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1139Dao dao;

    @Transactional
    public Map processPreDelete(HR1139Dto data) {

        Map result = dao.processPostDelete(data);

        return result;

    }

    @Transactional
    public Map processPostDelete(HR1139Dto data) {

        Map result = dao.processPostDelete(data);
        return result;

    }

    @Transactional
    public List<HR1139Dto> processApplyDeffIncrement(List<HR1139Dto> masterList) {

        for (HR1139Dto data : masterList) {

            data = dao.processApplyDeffIncrement(data);

        }

        return masterList;

    }

}
